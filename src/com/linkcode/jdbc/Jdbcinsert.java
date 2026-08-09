package com.linkcode.jdbc;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Jdbcinsert {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
//		1. Load the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
//		2.open Connection
		Connection connection =  DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc?user=root&password=Vaishu@2004");
		
//		3.Create / Prepare Statement
		Statement statement = connection.createStatement();
		int result=statement.executeUpdate("insert into student values(3,'geeta',89,'A')");
		
//		4.Process the result
		
		System.out.println("Query Ok "+result+" row's Affected!");
		
//		5.Close connection
		connection.close();
		statement.close();
		
		
	}

}
