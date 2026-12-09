package servlet;

import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import Factory.DBConnection;

@WebServlet("/LowStockServlet")
public class LowStockServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, Object>> lowStockList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            // use the correct column name 'stock' (not quantity)
            String sql = "SELECT id, name, category, stock, price FROM products WHERE stock <= ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 5); // threshold — change as needed
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> product = new HashMap<>();
                        product.put("id", rs.getInt("id"));
                        product.put("name", rs.getString("name"));
                        product.put("category", rs.getString("category"));
                        product.put("stock", rs.getInt("stock"));
                        product.put("price", rs.getDouble("price"));
                        lowStockList.add(product);
                    }
                }
            }

            request.setAttribute("lowStockList", lowStockList);
            request.getRequestDispatcher("lowStock.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
