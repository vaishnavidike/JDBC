package com.linkcode.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDelete {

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

        // 4. Execute Delete Query
        int result = statement.executeUpdate(
                "delete from student where roll=3");

        // 5. Check Result
        if(result > 0) {
            System.out.println("Data Deleted Successfully");
        } else {
            System.out.println("Data Not Deleted");
        }

        // 6. Close Connection
        statement.close();
        connection.close();
    }
}