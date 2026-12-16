
package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PgDb {

    public static Connection getConnection() throws SQLException {

        Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pg_db", 
        		"root", 
        		"Root@12345");

        return cn;

    }

}
