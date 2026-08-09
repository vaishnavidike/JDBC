package com.linkcode.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCUpdate {

    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static final String dburl =
            "jdbc:mysql://localhost:3306/jdbc?user=root&password=Vaishu@2004";

    private static Connection connection;
    private static Statement statement;

    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        // 1. Load Driver
        Class.forName(driver);

        // 2. Create Connection
        connection = DriverManager.getConnection(dburl);

        // 3. Create Statement
        statement = connection.createStatement();

        // 4. Execute Update Query
        int result = statement.executeUpdate("update student set name='Vaishnavi' where roll=1");

        // 5. Check Result
        if(result > 0) {
            System.out.println("Data Updated Successfully");
        } else {
            System.out.println("Data Not Updated");
        }

        // 6. Close Connection
        statement.close();
        connection.close();
    }
}