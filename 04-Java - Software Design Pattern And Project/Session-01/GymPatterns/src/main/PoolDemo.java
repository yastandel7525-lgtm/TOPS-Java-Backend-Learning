
package main;

import db.ConnectionPool;
import java.sql.Connection;

public class PoolDemo {

    public static void main(String[] args) {

        ConnectionPool p1 = ConnectionPool.getInstance();
        ConnectionPool p2 = ConnectionPool.getInstance();

        if (p1 == p2) {
            System.out.println("Both objects are same");
        }

        Connection cn1 = p1.borrowConnection();
        Connection cn2 = p1.borrowConnection();
        Connection cn3 = p1.borrowConnection();
        Connection cn4 = p1.borrowConnection();

        System.out.println("First connection: " + cn1);
        System.out.println("Second connection: " + cn2);
        System.out.println("Third connection: " + cn3);
        System.out.println("Fourth connection: " + cn4);

        if (cn4 == null) {
            System.out.println("Fourth borrow returned null");
        }

        p1.returnConnection(cn1);
        p1.returnConnection(cn2);
        p1.returnConnection(cn3);
    }
}
