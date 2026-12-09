	package servlet;
	import beans.mineProduct;
	import dao.mineProductDAO;

	import java.io.*;
	import javax.servlet.*;
	import javax.servlet.http.*;
	import java.io.IOException;
	import javax.servlet.ServletException;
	import javax.servlet.http.HttpServlet;
	import javax.servlet.http.HttpServletRequest;
	import javax.servlet.http.HttpServletResponse;
	
	public class ProductServlet extends HttpServlet {
	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	
	        String name = request.getParameter("name");
	        int quantity = Integer.parseInt(request.getParameter("quantity"));
	        double price = Double.parseDouble(request.getParameter("price"));
	
	        mineProduct p = new mineProduct();
	        p.setName(name);
	        p.setQuantity(quantity);
	        p.setPrice(price);
	
	        try {
	            int result = new mineProductDAO().addProduct(p);
	            PrintWriter out = response.getWriter();
	            if (result > 0) {
	            	response.sendRedirect(request.getContextPath() + "/nextpage.html");
	            } else {
	               out.print("failed to insert");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
