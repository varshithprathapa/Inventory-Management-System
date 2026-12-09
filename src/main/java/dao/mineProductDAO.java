package dao;
import beans.mineProduct;
import Factory.DBConnection;

import java.sql.*;
public class mineProductDAO {
	 public int addProduct(mineProduct p) throws Exception {
		 
	        String sql = "INSERT INTO products(name, quantity, price) VALUES (?, ?, ?)";
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, p.getName());
	        ps.setInt(2, p.getQuantity());
	        ps.setDouble(3, p.getPrice());
	        int rows = ps.executeUpdate();
	        con.close();
	        return rows;
		 
	 }
	
}

