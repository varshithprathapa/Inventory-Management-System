package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import Factory.DBConnection;
import beans.Sale;

public class SaleDAO {

    public boolean addSale(Sale sale) {
        String insertSale = "INSERT INTO sales (customerName, productId, productName, category, quantity, salePrice, created_at) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String updateStock = "UPDATE products SET stock = stock - ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            // Insert sale record
            try (PreparedStatement ps1 = con.prepareStatement(insertSale)) {
                ps1.setString(1, sale.getCustomerName());
                ps1.setInt(2, sale.getProductId());
                ps1.setString(3, sale.getProductName());
                ps1.setString(4, sale.getCategory());
                ps1.setInt(5, sale.getQuantity());
                ps1.setDouble(6, sale.getSalePrice());
                ps1.setTimestamp(7, sale.getCreatedAt());
                ps1.executeUpdate();
            }

            // Update product stock
            try (PreparedStatement ps2 = con.prepareStatement(updateStock)) {
                ps2.setInt(1, sale.getQuantity());
                ps2.setInt(2, sale.getProductId());
                ps2.executeUpdate();
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
