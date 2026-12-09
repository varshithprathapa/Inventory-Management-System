package dao;

import java.sql.*;
import java.util.*;
import Factory.DBConnection;
import beans.Product;

public class ProductDAO {

    // ✅ Add new product
    public boolean addProduct(Product p) {
        String sql = "INSERT INTO products (name, category, stock, price, supplier) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setInt(3, p.getStock());
            ps.setDouble(4, p.getPrice());
            ps.setString(5, p.getSupplier());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Fetch all products (now includes created_at)
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),
                        rs.getString("supplier"),
                        rs.getTimestamp("created_at") // ✅ added
                );
                products.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

 // ✅ Delete a product by ID
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    // ✅ Add or update stock
    public boolean addOrUpdateStock(int id, String name, String category, int stock, double price, String supplier) {
        String sqlCheck = "SELECT id FROM products WHERE id=?";
        String sqlUpdate = "UPDATE products SET name=?, category=?, stock=stock+?, price=?, supplier=? WHERE id=?";
        String sqlInsert = "INSERT INTO products (id, name, category, stock, price, supplier) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, id);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setString(1, name);
                psUpdate.setString(2, category);
                psUpdate.setInt(3, stock);
                psUpdate.setDouble(4, price);
                psUpdate.setString(5, supplier);
                psUpdate.setInt(6, id);
                return psUpdate.executeUpdate() > 0;
            } else {
                PreparedStatement psInsert = con.prepareStatement(sqlInsert);
                psInsert.setInt(1, id);
                psInsert.setString(2, name);
                psInsert.setString(3, category);
                psInsert.setInt(4, stock);
                psInsert.setDouble(5, price);
                psInsert.setString(6, supplier);
                return psInsert.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
