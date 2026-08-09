package com.linkcode.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCSelect {
	
	private static final String driver ="com.mysql.cj.jdbc.Driver";
	private static final String dburl="jdbc:mysql://localhost:3306/jdbc?user=root&password=Vaishu@2004";
	private static Connection connection;
	private static Statement statement;
	private static ResultSet set;
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
//		1. load the driver
		Class.forName(driver);
		//2. open connection
		connection=DriverManager.getConnection(dburl);
		statement = connection.createStatement();
		
		set = statement.executeQuery("select * from student");
		
		
		while(set.next()) {
			System.out.println(set.getInt(1)+"||"+set.getString(2)+"||"+set.getDouble(3)+"||"+set.getString(4));
			
		}
		
		connection.close();
		statement.close();
		
		
	}

}
