package com.linkcode.jdbc.PrepareStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SwiggyLite {
	
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("---------Welcome To Swiggy Lite---------");
		System.out.println("1.Create a Account");
		System.out.println("2.Login");
		System.out.println("----------------------------------------");
		System.out.println("Enter Your Choice:");
		int ch=sc.nextInt();
		
		switch(ch) {
		case 1->signUp();
		case 2->Login();
		}
		
	}
	
	public static Connection dbConnect() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =  DriverManager.getConnection("jdbc:mysql://localhost:3306/practice?user=root&password=Vaishu@2004");
		return connection;
	}
	private static void Login() throws SQLException, ClassNotFoundException {
		Connection connection = dbConnect();
		sc.nextLine();

	    System.out.print("Enter Email : ");
	    String email = sc.nextLine();

	    System.out.print("Enter Password : ");
	    String pass = sc.nextLine();

	    PreparedStatement ps = connection.prepareStatement(
	            "select * from user where email=? and pass=?");

	    ps.setString(1, email);
	    ps.setString(2, pass);

	    ResultSet rs = ps.executeQuery();

	    if (rs.next()) {
	        System.out.println("Login Successful...");
	        System.out.println("Welcome " + rs.getString("username"));
	    } else {
	        System.out.println("Invalid Email or Password");
	    }

	    rs.close();
	    ps.close();
	    connection.close();
	
	}
	private static void signUp() throws ClassNotFoundException, SQLException {
		Connection connection = dbConnect();
		sc.nextLine();

	    System.out.print("Enter Username : ");
	    String username = sc.nextLine();

	    System.out.print("Enter Email : ");
	    String email = sc.nextLine();

	    System.out.print("Enter Password : ");
	    String pass = sc.nextLine();

	    System.out.print("Enter Mobile : ");
	    long mobile = sc.nextLong();

	    sc.nextLine();

	    System.out.print("Enter Location : ");
	    String loc = sc.nextLine();

	    PreparedStatement ps =
	            connection.prepareStatement("insert into user values(?,?,?,?,?)");

	    ps.setString(1, username);
	    ps.setString(2, email);
	    ps.setString(3, pass);
	    ps.setLong(4, mobile);
	    ps.setString(5, loc);

	    int res = ps.executeUpdate();

	    if (res > 0)
	        System.out.println("Account Created Successfully...");
	    else
	        System.out.println("Account Creation Failed.");

	    ps.close();
	    connection.close();
	}

}
