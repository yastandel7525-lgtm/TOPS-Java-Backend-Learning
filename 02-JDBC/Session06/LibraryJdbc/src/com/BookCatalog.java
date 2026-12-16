package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookCatalog {

    static String url = "jdbc:mysql://localhost:3306/library_db";
    static String user = "root";
    static String password = "Root@12345";

    public static void listByCategory(String category) {

        String sql = "select * from books where category=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection cn = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setString(1, category);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {
                        found = true;

                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("title") + " " +
                            rs.getString("author") + " " +
                            rs.getString("category") + " " +
                            rs.getInt("copies_available")
                        );
                    }

                    if (found == false) {
                        System.out.println("No books found");
                    }
                }
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Could not read books: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        System.out.println("Science Books");
        listByCategory("Science");

        System.out.println("\nPoetry Books");
        listByCategory("Poetry");

        System.out.println("\nWrong Password Test");

        password = "wrong123";
        listByCategory("Science");

        password = "root";
    }
}