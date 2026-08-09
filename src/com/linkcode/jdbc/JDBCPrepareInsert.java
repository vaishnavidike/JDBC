

package com.linkcode.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class JDBCPrepareInsert {
	private static final String driver ="com.mysql.cj.jdbc.Driver";
	private static final String dburl="jdbc:mysql://localhost:3306/jdbc?user=root&password=Vaishu@2004";
	private static Connection connection;
	private static PreparedStatement statement;
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Scanner sc= new Scanner(System.in);
		Class.forName(driver);
		connection=DriverManager.getConnection(dburl);
		statement=connection.prepareStatement("insert into student values(?,?,?,?)");
		System.out.println("Enter roll no.");
		statement.setInt(1, sc.nextInt());
		System.out.println("Enetr student name");
		statement.setString(2, sc.next());
		System.out.println("Enter Student Marks");
		statement.setDouble(3, sc.nextDouble());
	    System.out.println("Enter grade");
	    statement.setString(4, sc.next());
	    
	    
	    int result=statement.executeUpdate();
	    System.out.println("Query ok "+result+" rows affected");
	    connection.close();
	}

}
