package servlet;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import Factory.DBConnection;

@WebServlet("/ViewSalesServlet")
public class ViewSalesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, Object>> salesList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM sales ORDER BY created_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> sale = new HashMap<>();
                sale.put("customerName", rs.getString("customerName"));
                sale.put("productId", rs.getInt("productId"));
                sale.put("productName", rs.getString("productName"));
                sale.put("category", rs.getString("category"));
                sale.put("quantity", rs.getInt("quantity"));
                sale.put("salePrice", rs.getDouble("salePrice"));
                sale.put("created_at", rs.getTimestamp("created_at"));
                salesList.add(sale);
            }

            rs.close();
            ps.close();

            request.setAttribute("salesList", salesList);
            request.getRequestDispatcher("viewSales.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
