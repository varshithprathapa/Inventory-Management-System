package servlet;

import dao.ProductDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/DeleteProductServlet")
public class DeleteProductServlet extends HttpServlet {

    private final ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        boolean deleted = dao.deleteProduct(id);

        if (deleted) {
            response.sendRedirect("ViewProductsServlet?msg=deleted");
        } else {
            response.sendRedirect("ViewProductsServlet?msg=error");
        }
    }
}
