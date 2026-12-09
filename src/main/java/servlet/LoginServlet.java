package servlet;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Factory.DBConnection;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // POST login
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = safe(request.getParameter("email"));
        String password = request.getParameter("password"); // don't trim password

        if (email.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("error", "Please provide both email and password.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // Hash the incoming password using same algorithm used at signup
        String hashedPassword;
        try {
            hashedPassword = sha256(password);
        } catch (NoSuchAlgorithmException ex) {
            ex.printStackTrace();
            request.setAttribute("error", "Server error. Try again later.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // Query DB: get stored hash for the email and compare
        String sql = "SELECT id, username, password FROM users WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password");
                    if (storedHash != null && storedHash.equals(hashedPassword)) {
                        // Successful login
                        HttpSession session = request.getSession();
                        session.setAttribute("username", rs.getString("username"));
                        session.setAttribute("userId", rs.getInt("id"));
                        session.setAttribute("userEmail", email);
                        response.sendRedirect("DashboardServlet");
                        return;
                    } else {
                        // Wrong password
                        request.setAttribute("error", "Invalid email or password.");
                        request.getRequestDispatcher("/login.jsp").forward(request, response);
                        return;
                    }
                } else {
                    // No user with that email
                    request.setAttribute("error", "Invalid email or password.");
                    request.getRequestDispatcher("/login.jsp").forward(request, response);
                    return;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    // Helper: trim and null-safe
    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    // SHA-256 hashing (same as SignupServlet). For production use BCrypt/Argon2 + salt.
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
