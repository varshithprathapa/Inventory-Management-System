<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, beans.Product" %>
<%
String msg = request.getParameter("msg");
if ("deleted".equals(msg)) {
%>
    <p style="color:green;">✅ Product deleted successfully!</p>
<%
} else if ("error".equals(msg)) {
%>
    <p style="color:red;">❌ Failed to delete product. Try again.</p>
<%
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Products - IMS</title>
    <link rel="stylesheet" href="style.css">
    
    
    <style>
    /* Section Styling */
section.content {
    padding: 30px;
    background-color: #f9f9f9;
    max-width: 1000px;
    margin: 20px auto;
    border-radius: 10px;
    box-shadow: 0 3px 15px rgba(0,0,0,0.1);
}

section.content h2 {
    font-size: 28px;
    color: #2c3e50;
    margin-bottom: 20px;
    text-align: center;
}

/* Table Styling */
table.data-table {
    width: 100%;
    border-collapse: collapse;
    background-color: #fff;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

table.data-table thead {
    background-color: #2c3e50;
    color: #fff;
}

table.data-table thead th {
    padding: 12px 15px;
    font-weight: 600;
    text-align: left;
}

table.data-table tbody tr {
    border-bottom: 1px solid #ddd;
    transition: background 0.3s;
}

table.data-table tbody tr:hover {
    background-color: #f1f1f1;
}

table.data-table tbody td {
    padding: 12px 15px;
}

/* Action Buttons */
.btn {
    padding: 6px 12px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    color: #fff;
    font-size: 14px;
    margin-right: 5px;
    transition: 0.3s;
}

.btn-stock {
    background-color: #3498db;
}

.btn-sale {
    background-color: #27ae60;
}

.btn-purchase {
    background-color: #f39c12;
}

.btn-stock:hover {
    background-color: #2980b9;
}

.btn-sale:hover {
    background-color: #1e8449;
}

.btn-purchase:hover {
    background-color: #d68910;
}

/* Responsive Table */
@media (max-width: 768px) {
    table.data-table thead {
        display: none;
    }

    table.data-table, table.data-table tbody, table.data-table tr, table.data-table td {
        display: block;
        width: 100%;
    }

    table.data-table tr {
        margin-bottom: 15px;
        border-bottom: 2px solid #eee;
    }

    table.data-table td {
        text-align: right;
        padding-left: 50%;
        position: relative;
    }

    table.data-table td::before {
        content: attr(data-label);
        position: absolute;
        left: 15px;
        width: 50%;
        font-weight: 600;
        text-align: left;
    }
}
    </style>
</head>
<body>
<jsp:include page="dashboard.jsp" />

<section class="content">
    <h2>Products List</h2>
    <table class="data-table">
        <thead>
            <tr>
                <th>Product ID</th>
                <th>Name</th>
                <th>Category</th>
                <th>Stock</th>
                <th>Price</th>
                <th>Supplier</th>
                <th>Date</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
<% 
    List<Product> products = (List<Product>) request.getAttribute("products");
    if (products != null) {
        for (Product p : products) {
%>
<tr>
    <td data-label="Product ID"><%= p.getId() %></td>
    <td data-label="Name"><%= p.getName() %></td>
    <td data-label="Category"><%= p.getCategory() %></td>
    <td data-label="Stock"><%= p.getStock() %></td>
    <td data-label="Price">₹ <%= p.getPrice() %></td>
    <td data-label="Supplier"><%= p.getSupplier() != null ? p.getSupplier() : "-" %></td>
    <td><%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(p.getCreatedAt()) %></td>
	<td>
            <a href="DeleteProductServlet?id=<%= p.getId() %>"
               onclick="return confirm('Are you sure you want to delete this product?');">
               Delete
            </a>
        </td>
</tr>
<% 
        }
    } else {
%>
<tr>
    <td colspan="7" style="text-align:center;">No products found.</td>
</tr>
<% } %>
</tbody>
    </table>
</section>
</body>
</html>
