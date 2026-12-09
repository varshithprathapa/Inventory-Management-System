package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Factory.DBConnection;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            // 1. Total Products
            String totalProductsQuery = "SELECT COUNT(*) AS total FROM products";
            PreparedStatement ps1 = con.prepareStatement(totalProductsQuery);
            ResultSet rs1 = ps1.executeQuery();
            int totalProducts = 0;
            if (rs1.next()) totalProducts = rs1.getInt("total");
            rs1.close();
            ps1.close();

            // 2. Low Stock (stock < 10)
            String lowStockQuery = "SELECT COUNT(*) AS lowStock FROM products WHERE stock < 10";
            PreparedStatement ps2 = con.prepareStatement(lowStockQuery);
            ResultSet rs2 = ps2.executeQuery();
            int lowStock = 0;
            if (rs2.next()) lowStock = rs2.getInt("lowStock");
            rs2.close();
            ps2.close();

            // 3. Total Sales (using column sasaleslePrice)
            String totalSalesQuery = "SELECT SUM(quantity * salePrice) AS totalSales FROM sales";
            PreparedStatement ps3 = con.prepareStatement(totalSalesQuery);
            ResultSet rs3 = ps3.executeQuery();
            double totalSales = 0;
            if (rs3.next()) totalSales = rs3.getDouble("totalSales");
            rs3.close();
            ps3.close();

            // Set attributes for JSP
            request.setAttribute("totalProducts", totalProducts);
            request.setAttribute("lowStock", lowStock);
            request.setAttribute("totalSales", "₹ " + String.format("%.2f", totalSales));

            // Forward to dashboard.jsp
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
   
    }
}
