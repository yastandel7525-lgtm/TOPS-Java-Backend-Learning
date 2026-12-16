
import java.sql.*;
import java.util.Enumeration;

public class JdbcLayersCheck {

    public static void main(String[] args) {

        System.out.println("DriverManager: " + DriverManager.class.getName());

        System.out.println("Connection: " + Connection.class.getName());

        System.out.println("Statement: " + Statement.class.getName());

        Enumeration<Driver> e = DriverManager.getDrivers();

        int count = 0;

        while (e.hasMoreElements()) {
            e.nextElement();
            count++;
        }

        System.out.println("Registered drivers: " + count);

    }

}
