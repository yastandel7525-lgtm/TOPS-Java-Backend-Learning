
package com;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.Driver;
import java.util.Enumeration;

public class JdbcLayersCheck {

    public static void main(String[] args) {

        System.out.println("DriverManager : " + DriverManager.class.getName());

        System.out.println("Connection : " + Connection.class.getName());

        System.out.println("Statement : " + Statement.class.getName());

        Enumeration<Driver> e = DriverManager.getDrivers();

        int i = 0;

        while(e.hasMoreElements()) {
            e.nextElement();
            i++;
        }

        System.out.println("Registered drivers: " + i);

    }
}