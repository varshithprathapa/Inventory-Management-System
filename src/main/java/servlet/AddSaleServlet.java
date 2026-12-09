package servlet;

import java.io.IOException;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import beans.Sale;
import dao.SaleDAO;

@WebServlet("/AddSaleServlet")
public class AddSaleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private SaleDAO saleDAO = new SaleDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get form parameters
            String customerName = request.getParameter("customerName");
            int productId = Integer.parseInt(request.getParameter("productId"));
            String productName = request.getParameter("productName");
            String category = request.getParameter("category");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            double salePrice = Double.parseDouble(request.getParameter("salePrice"));

            // Create Sale object
            Sale sale = new Sale(customerName, productId, productName, category, quantity, salePrice, new Timestamp(System.currentTimeMillis()));

            // Add sale and update stock
            boolean success = saleDAO.addSale(sale);

            if (success) {
                response.sendRedirect("ViewProductsServlet");
            } else {
                response.getWriter().println("Error: Unable to record sale.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
