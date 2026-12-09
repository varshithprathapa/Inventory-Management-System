<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Stock - IMS</title>
    <link rel="stylesheet" href="addStock.css">
    <style>
    /* Section Styling */
section.content {
    max-width: 500px;
    margin: 30px auto;
    padding: 30px;
    background-color: #f9f9f9;
    border-radius: 10px;
    box-shadow: 0 3px 15px rgba(0,0,0,0.1);
}

section.content h2 {
    font-size: 26px;
    color: #2c3e50;
    text-align: center;
    margin-bottom: 25px;
}

/* Form Styling */
form {
    display: flex;
    flex-direction: column;
    gap: 20px;
}

form label {
    font-weight: 600;
    color: #2c3e50;
}

form input[type="number"],
form input[type="text"],
form select {
    padding: 10px;
    border-radius: 5px;
    border: 1px solid #ccc;
    font-size: 16px;
    outline: none;
    transition: border-color 0.3s, box-shadow 0.3s;
}

form input:focus,
form select:focus {
    border-color: #3498db;
    box-shadow: 0 0 5px rgba(52, 152, 219, 0.5);
}

/* Button Styling */
form button {
    padding: 12px;
    background-color: #27ae60;
    color: #fff;
    font-size: 16px;
    font-weight: 600;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    transition: background 0.3s, transform 0.2s;
}

form button:hover {
    background-color: #1e8449;
    transform: translateY(-2px);
}

/* Responsive */
@media (max-width: 500px) {
    section.content {
        padding: 20px;
    }

    form input,
    form select,
    form button {
        font-size: 14px;
        padding: 8px;
    }
}
    </style>
</head>
<body>
<jsp:include page="dashboard.jsp" />

<section class="content">
    <h2>Add / Update Stock</h2>
    <form action="AddStockServlet" method="post">
        <!-- Product ID -->
        <label for="productId">Product ID:</label>
        <input type="number" name="productId" id="productId" min="1" required placeholder="Enter product ID">

        <!-- Product Name -->
        <label for="name">Product Name:</label>
        <input type="text" name="name" id="name" required placeholder="Enter product name">

        <!-- Category -->
        <label for="category">Category:</label>
        <input type="text" name="category" id="category" placeholder="Enter product category">

        <!-- Supplier -->
        <label for="supplier">Supplier Name:</label>
        <input type="text" name="supplier" id="supplier" placeholder="Enter supplier name" required>

        <!-- Quantity -->
        <label for="quantity">Quantity:</label>
        <input type="number" name="quantity" id="quantity" min="1" required placeholder="Enter quantity to add">

        <!-- Price -->
        <label for="price">Price:</label>
        <input type="number" step="0.01" name="price" id="price" min="1" required placeholder="Enter price of the each product ">

        <!-- Submit button -->
        <button type="submit">Add / Update Stock</button>
    </form>
</section>
</body>
</html>
