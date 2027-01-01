
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

public class ConnectionPool {

    private static final ConnectionPool obj = new ConnectionPool();

    ArrayList<Connection> list = new ArrayList<Connection>();

    private ConnectionPool() {

        try {

            for (int i = 1; i <= 3; i++) {

                Connection cn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/gymdb",
                        "root",
                        "sony");

                list.add(cn);
            }

            System.out.println("Connection Pool Created");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static ConnectionPool getInstance() {
        return obj;
    }

    public Connection borrowConnection() {

        if (list.size() > 0) {

            Connection cn = list.remove(0);
            return cn;

        } else {

            return null;
        }
    }

    public void returnConnection(Connection cn) {

        if (cn != null) {
            list.add(cn);
        }
    }
}
