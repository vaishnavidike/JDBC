package com.linkcode.jdbc.productInventory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductInventory {
	
	private static final String driver ="com.mysql.cj.jdbc.Driver";
	private static final String dburl="jdbc:mysql://localhost:3306/jdbc?user=root&password=Vaishu@2004";
	private static Connection connection;
	private static PreparedStatement statement;
	
	public Connection dbConnect() throws ClassNotFoundException, SQLException {
		Class.forName(driver);
		connection=DriverManager.getConnection(dburl);

     	return connection;
		
	}

	public void addProduct(Product product) throws ClassNotFoundException, SQLException {
//		Connection connection =dbConnect();
//		connection.prepareCall("insert");
		statement=dbConnect().prepareStatement("insert into product values(?, ?, ?, ?)");
		statement.setInt(1, product.getPid());
		statement.setString(2, product.getPname());
		statement.setDouble(3, product.getPrice());
		statement.setInt(4, product.getQn());
		int result=statement.executeUpdate();
		System.out.println("Query ok "+result+ " rows affected!");
		connection.close();
		statement.close();
		
		
	}
	
	public void searchProduct(int id) throws ClassNotFoundException, SQLException {
//		Connection connection =dbConnect();
//		connection.prepareCall("select * from student");
		statement = dbConnect().prepareStatement("Select * from product where pid=?");
		statement.setInt(1, id);
		ResultSet set = statement.executeQuery();
		
			while(set.next()) {
			System.out.println(set.getInt(1)+"||"+set.getString(2)+"||"+set.getDouble(3)+"||"+set.getInt(4));
		
		    connection.close();
		    statement.close();
		    return;
	}
			System.out.println("Product not found!");
			connection.close();
			statement.close();
	
		
	}

	public void displayProducts() throws ClassNotFoundException, SQLException {
		statement=dbConnect().prepareStatement("select * from product");
		ResultSet set=statement.executeQuery();
		while(set.next()) {
			System.out.println(set.getInt(1)+"||"+set.getString(2)+"||"+set.getDouble(3)+"||"+set.getInt(4));
				
		}
		statement.close();
		connection.close();
		
	}

	public void updateProduct(int id, String query) throws ClassNotFoundException, SQLException {
		statement = dbConnect().prepareStatement(query);
		statement.setInt(1, id);
         int result=statement.executeUpdate();
         System.out.println("Query ok"+result+" rows affected");
         
         connection.close();
         statement.close();
	}

	public void deleteProduct(int id) throws ClassNotFoundException, SQLException {

	    statement = dbConnect().prepareStatement(
	            "delete from product where pid=?");

	    statement.setInt(1, id);

	    int result = statement.executeUpdate();

	    if(result > 0) {
	        System.out.println("Product deleted successfully!");
	    } else {
	        System.out.println("Product not found!");
	    }

	    statement.close();
	    connection.close();
	}
	

}
