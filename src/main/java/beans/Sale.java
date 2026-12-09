package beans;

import java.sql.Timestamp;

public class Sale {
    private String customerName;
    private int productId;
    private String productName;
    private String category;
    private int quantity;
    private double salePrice;
    private Timestamp createdAt;

    public Sale() {}

    public Sale(String customerName, int productId, String productName, String category, int quantity, double salePrice, Timestamp createdAt) {
        this.customerName = customerName;
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.salePrice = salePrice;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getSalePrice() { return salePrice; }
    public void setSalePrice(double salePrice) { this.salePrice = salePrice; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
