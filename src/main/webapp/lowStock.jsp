<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Low Stock Products - IMS</title>
    <link rel="stylesheet" href="style.css">
    <style>
        /* Section Styling */
        section.content {
            padding: 30px;
            background-color: #f9f9f9;
            max-width: 1000px;
            margin: 30px auto;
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

        /* Low stock warning color */
        .low {
            color: #e74c3c;
            font-weight: bold;
        }

        /* Back button */
        .btn-back {
            display: inline-block;
            margin-top: 20px;
            background-color: #3498db;
            color: white;
            padding: 10px 18px;
            text-decoration: none;
            border-radius: 5px;
            transition: 0.3s;
        }

        .btn-back:hover {
            background-color: #2980b9;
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
    <h2>Low Stock Products</h2>

    <%
        List<Map<String, Object>> list = (List<Map<String, Object>>) request.getAttribute("lowStockList");
        if (list != null && !list.isEmpty()) {
    %>
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Product Name</th>
                    <th>Category</th>
                    <th>Stock</th>
                    <th>Price (₹)</th>
                </tr>
            </thead>
            <tbody>
                <% for (Map<String, Object> p : list) { %>
                    <tr>
                        <td data-label="ID"><%= p.get("id") %></td>
                        <td data-label="Product Name"><%= p.get("name") %></td>
                        <td data-label="Category"><%= p.get("category") %></td>
                        <td data-label="Stock" class="<%= (int)p.get("stock") <= 2 ? "low" : "" %>">
                            <%= p.get("stock") %>
                        </td>
                        <td data-label="Price">₹ <%= p.get("price") %></td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    <% } else { %>
        <p style="text-align:center; color:#999;">No low stock products found.</p>
    <% } %>

</section>

</body>
</html>
