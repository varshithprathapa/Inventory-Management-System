<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - IMS</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <header class="dashboard-header">
        <h1 >Inventory Management System</h1>
        <nav>
            <ul>
                <li><a href="DashboardServlet" >Dashboard</a></li>
                <li><a href="ViewProductsServlet">Products</a></li>
                <li><a href="addstock.jsp">Add Stock</a></li>
                <li><a href="addSale.jsp">Sales</a></li>
                <li><a href="ViewSalesServlet">View Sales</a></li>               
                <li><a href="LogoutServlet">Logout</a></li>
            </ul>
        </nav>
    </header>

    <% 
String currentPage = request.getRequestURI(); 
if (currentPage.endsWith("DashboardServlet") || currentPage.endsWith("dashboard.jsp")) { 
%>



<br> <br>
	 <h2>Welcome back, <%= session.getAttribute("username") != null ? session.getAttribute("username") : "User" %>!</h2>
        <p>Here’s a quick overview of your inventory system.</p>
<br> <br>

    <!-- Cards Section -->
    <div class="cards-container">
   <a href="ViewProductsServlet" style="text-decoration:none; color:inherit;">    
        <div class="card">
            <h3>Total Products</h3>
            <p id="total-products"><%= request.getAttribute("totalProducts") != null ? request.getAttribute("totalProducts") : "0" %></p>
        </div>
    </a>
 <a href="LowStockServlet" style="text-decoration:none; color:inherit;">
    <div class="card">
        <h3>Low Stock Items</h3>
        <p id="low-stock"><%= request.getAttribute("lowStock") != null ? request.getAttribute("lowStock") : "0" %></p>
    </div>
</a>

        <div class="card">
            <h3>Total Sales</h3>
            <p id="total-sales"><%= request.getAttribute("totalSales") != null ? request.getAttribute("totalSales") : "₹ 0" %></p>
        </div>
    </div>
<% } %>


    <footer>
        <p>Inventory Management System</p>
    </footer>
</body>
</html>
