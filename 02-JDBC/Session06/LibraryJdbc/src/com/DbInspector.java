package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class DbInspector {

    public static void printQuery(String sql) {

        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "Root@12345";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection cn = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = cn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                ResultSetMetaData rsmd = rs.getMetaData();

                int count = rsmd.getColumnCount();

                for (int i = 1; i <= count; i++) {
                    System.out.print(rsmd.getColumnLabel(i) + "\t");
                }

                System.out.println();

                while (rs.next()) {

                    for (int i = 1; i <= count; i++) {
                        System.out.print(rs.getString(i) + "\t");
                    }

                    System.out.println();
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "Root@12345";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection cn = DriverManager.getConnection(url, user, password)) {

                DatabaseMetaData dbmd = cn.getMetaData();

                System.out.println("Database Product Name : " +
                        dbmd.getDatabaseProductName());

                System.out.println("Driver Name : " +
                        dbmd.getDriverName());
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        System.out.println("\nAll Books");

        printQuery("SELECT * FROM books");

        System.out.println("\nBooks with Available Copies");

        printQuery("SELECT title, author FROM books WHERE copies_available > 0");
    }
}