package com.hjproject.helloworld;

import java.sql.*;

public class ConnectionManager {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/riora_fashions_prod"; // table details
            // String url = "jdbc:mysql://localhost:3306/riora_fashions_test_temp";
            String username = "root"; // MySQL credentials
            String password = "relnetapps123";

            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println(
                    "Connection Established successfully");
            return connection;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Connection getProdConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/riora_fashions_prod"; // table details
            // String url = "jdbc:mysql://localhost:3306/riora_fashions_test_temp";
            String username = "root"; // MySQL credentials
            String password = "relnetapps123";

            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println(
                    "Connection Established to Prod successfully");
            return connection;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Connection getStockConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/lasaaraa_dev"; // table details //Need to change to stockapp
            // String url = "jdbc:mysql://localhost:3306/riora_fashions_test_temp";
            String username = "root"; // MySQL credentials
            String password = "relnetapps123";

            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println(
                    "Connection Established to Stock app successfully");
            return connection;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
