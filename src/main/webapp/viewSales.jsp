<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Sales List - IMS</title>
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

        /* Back Button */
        a.back-btn {
            display: inline-block;
            margin: 20px auto 0;
            padding: 10px 20px;
            background-color: #2c3e50;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            transition: 0.3s;
            font-weight: 500;
        }

        a.back-btn:hover {
            background-color: #1a252f;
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
    <h2>Sales Records</h2>

    <table class="data-table">
        <thead>
            <tr>
                <th>Customer Name</th>
                <th>Product ID</th>
                <th>Product Name</th>
                <th>Category</th>
                <th>Quantity</th>
                <th>Sale Price</th>
                <th>Date</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Map<String, Object>> salesList = (List<Map<String, Object>>) request.getAttribute("salesList");
            if (salesList != null && !salesList.isEmpty()) {
                for (Map<String, Object> sale : salesList) {
        %>
            <tr>
                <td data-label="Customer Name"><%= sale.get("customerName") %></td>
                <td data-label="Product ID"><%= sale.get("productId") %></td>
                <td data-label="Product Name"><%= sale.get("productName") %></td>
                <td data-label="Category"><%= sale.get("category") %></td>
                <td data-label="Quantity"><%= sale.get("quantity") %></td>
                <td data-label="Sale Price">₹ <%= sale.get("salePrice") %></td>
                <td data-label="Date"><%= sale.get("created_at") %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="7" style="text-align:center;">No sales records found.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

   
</section>

</body>
</html>
