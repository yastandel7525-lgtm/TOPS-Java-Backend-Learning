
package com;

import java.sql.Connection;
import java.sql.SQLException;

public class GymDbCheck {

    public static void main(String[] args) {

        try {

            Connection cn = GymDb.getConnection();

            System.out.println(cn.getCatalog());

            System.out.println(cn.isValid(2));

            cn.close();

            System.out.println(cn.isClosed());

        } catch(SQLException e) {

            e.printStackTrace();

        }

    }
}
