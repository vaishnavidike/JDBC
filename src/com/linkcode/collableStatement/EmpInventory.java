package com.linkcode.collableStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.CallableStatement;

public class EmpInventory {
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Scanner sc=new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=Vaishu@2004");
		System.out.println("Enter emp no:");
		CallableStatement statement=connection.prepareCall("call showEmp11("+sc.nextInt()+")");
		ResultSet set=statement.executeQuery();
		while(set.next()) {
			System.out.println(set.getInt(1)+"||"+set.getString(2)+"||"+set.getString(3));
		}
		statement.close();
		set.close();
	}

}
