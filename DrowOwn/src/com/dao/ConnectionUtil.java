package com.dao;


import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionUtil {
    public static Connection getConnection() {
        try {
            // STEP 1: Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // STEP 2: Return connection
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/project1", // ✅ Check spelling & case
                "root", // ✅ your username
                "root"  // ✅ your password
            );
        } catch (Exception e) {
            e.printStackTrace(); // ✅ See actual error in console
            return null;
        }
    }
}
