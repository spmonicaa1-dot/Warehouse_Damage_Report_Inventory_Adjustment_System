package com.warehouse.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

   
    private static final String USERNAME = "system";
    private static final String PASSWORD = "kavitha";
    
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";

    private static Connection connection = null;

    public static Connection getDBConnection() {
        try {
          
            if (connection == null || connection.isClosed()) {
                
                Class.forName("oracle.jdbc.driver.OracleDriver");
                
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
            return connection;
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null; 
        }
    }
}