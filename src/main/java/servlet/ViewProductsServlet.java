package servlet;

import dao.ProductDAO;
import beans.Product;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ViewProductsServlet")
public class ViewProductsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        loadProducts(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        loadProducts(request, response);
    }

    private void loadProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            ProductDAO dao = new ProductDAO();
            List<Product> productList = dao.getAllProducts();

            if (productList != null && !productList.isEmpty()) {
                request.setAttribute("products", productList);
            } else {
                request.setAttribute("products", null);
            }

            request.getRequestDispatcher("viewProducts.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading products: " + e.getMessage());
        }
    }
}
