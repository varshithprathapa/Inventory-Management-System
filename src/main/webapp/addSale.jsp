<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*, Factory.DBConnection" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Sale - IMS</title>
    <style>
        body, h2, label, input, select, button, section {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }
        body { background-color: #f4f6f8; padding: 20px; }
        section.content {
            max-width: 600px;
            margin: 40px auto;
            background-color: #fff;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }
        section.content h2 { text-align: center; margin-bottom: 25px; color: #333; }
        form label { display: block; margin-top: 15px; margin-bottom: 5px; font-weight: bold; color: #555; }
        form input, form select { width: 100%; padding: 10px 12px; border: 1px solid #ccc; border-radius: 6px; font-size: 14px; transition: border-color 0.3s; }
        form input:focus, form select:focus { border-color: #007bff; outline: none; }
        form button {
            display: block;
            width: 100%;
            padding: 12px;
            margin-top: 25px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        form button:hover { background-color: #0056b3; }
    </style>
    <script>
        function fillProductDetails() {
            var select = document.getElementById("productSelect");
            var selectedOption = select.options[select.selectedIndex];
            document.getElementById("productId").value = selectedOption.value;
            document.getElementById("productName").value = selectedOption.getAttribute("data-name");
            document.getElementById("category").value = selectedOption.getAttribute("data-category");
        }
    </script>
</head>
<body>
<jsp:include page="dashboard.jsp" />

<section class="content">
    <h2>Add Sale</h2>
    <form action="AddSaleServlet" method="post">
        <label for="customerName">Customer Name:</label>
        <input type="text" name="customerName" id="customerName" required>

        <label for="productSelect">Select Product:</label>
        <select id="productSelect" onchange="fillProductDetails()" required>
            <option value="">-- Select Product --</option>
            <%
                try (Connection con = DBConnection.getConnection()) {
                    String sql = "SELECT id, name, category FROM products";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        String category = rs.getString("category");
            %>
            <option value="<%=id%>" data-name="<%=name%>" data-category="<%=category%>">
                <%=name%> (<%=category%>)
            </option>
            <%
                    }
                    rs.close();
                    ps.close();
                } catch (Exception e) {
                    out.println("<option value=''>Error loading products</option>");
                }
            %>
        </select>

        <label for="productId">Product ID:</label>
        <input type="text" name="productId" id="productId" readonly required>

        <label for="productName">Product Name:</label>
        <input type="text" name="productName" id="productName" readonly required>

        <label for="category">Category:</label>
        <input type="text" name="category" id="category" readonly required>

        <label for="quantity">Quantity Sold:</label>
        <input type="number" name="quantity" id="quantity" min="1" required>

        <label for="salePrice">Sale Price:</label>
        <input type="number" name="salePrice" id="salePrice" min="0" step="0.01" required>

        <button type="submit">Record Sale</button>
    </form>
</section>
</body>
</html>