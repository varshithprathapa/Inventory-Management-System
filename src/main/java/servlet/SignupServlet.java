package servlet;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // configure DB for your environment
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/ims?useSSL=false&serverTimezone=UTC";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "vinnu369mysql";

    // Trusted email domains — update this list to add/remove trusted providers
    private static final List<String> TRUSTED_DOMAINS = Arrays.asList(
            "gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "icloud.com"
    );

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // read values
        String username = safe(request.getParameter("username"));
        String email = safe(request.getParameter("email"));
        String password = request.getParameter("password"); // do not trim password

        // Server-side validation
        String validationError = validateInputs(username, email, password);
        if (validationError != null) {
            request.setAttribute("error", validationError);
            // forward back to JSP (preserve inputs via request parameters)
            request.getRequestDispatcher("/signup.jsp").forward(request, response);
            return;
        }

        // Hash password (SHA-256) - demo only; use BCrypt in production
        String hashed;
        try {
            hashed = sha256(password);
        } catch (NoSuchAlgorithmException e) {
            request.setAttribute("error", "Server error hashing password.");
            request.getRequestDispatcher("/signup.jsp").forward(request, response);
            return;
        }

        // DB insert with uniqueness checks
        try (Connection con = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {
            // Ensure email uniqueness
            String sqlCheckEmail = "SELECT id FROM users WHERE email = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlCheckEmail)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        request.setAttribute("error", "Email is already registered. Try logging in.");
                        request.getRequestDispatcher("/signup.jsp").forward(request, response);
                        return;
                    }
                }
            }

            // Ensure username uniqueness
            String sqlCheckUser = "SELECT id FROM users WHERE username = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlCheckUser)) {
                ps.setString(1, username);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        request.setAttribute("error", "Username already taken. Choose another (max 12 chars).");
                        request.getRequestDispatcher("/signup.jsp").forward(request, response);
                        return;
                    }
                }
            }

            // Insert new user
            String insertSql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, hashed);
                int added = ps.executeUpdate();
                if (added > 0) {
                    // success - you may want to redirect to login or dashboard
                    request.getSession().setAttribute("username", username);
                    response.sendRedirect("login.html"); // or dashboard
                    return;
                } else {
                    request.setAttribute("error", "Signup failed. Please try again.");
                    request.getRequestDispatcher("/signup.jsp").forward(request, response);
                    return;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/signup.jsp").forward(request, response);
        }
    }

    // Helper: trim and null-safe
    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    // Server-side validation rules
    private String validateInputs(String username, String email, String password) {
        if (username == null || username.length() == 0 || username.length() > 12) {
            return "Username must be 1 to 12 characters long.";
        }
        if (!username.matches("^[A-Za-z0-9_]{1,12}$")) {
            return "Username may contain only letters, digits and underscore (max 12 chars).";
        }

        if (email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$")) {
            return "Please enter a valid email address.";
        }
        // domain validation (trusted domains)
        String domain = "";
        int idx = email.indexOf('@');
        if (idx >= 0 && idx < email.length() - 1) {
            domain = email.substring(idx + 1).toLowerCase();
        }
        if (!TRUSTED_DOMAINS.contains(domain)) {
            return "Email domain not allowed. Use a trusted provider (e.g., gmail.com).";
        }

        if (password == null || password.length() < 8) {
            return "Password must be at least 8 characters long.";
        }
        if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!()_+\\-{}\\[\\]:;\"'<>,.?/\\\\|~`]).{8,}$")) {
            return "Password must include at least one uppercase letter, one lowercase letter, one number and one special character.";
        }

        return null;
    }

    // SHA-256 hashing - demo only
    private String sha256(String base) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(base.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
