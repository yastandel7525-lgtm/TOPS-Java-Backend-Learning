package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {

    public static boolean tryConnect(String url, String user, String password) {

        Connection cn = null;

        try {

            cn = DriverManager.getConnection(url, user, password);

            System.out.println("Connected successfully");
            return true;

        } catch (SQLException e) {

            System.out.println("Error : " + e.getMessage() + " State : " + e.getSQLState() + " Code : " + e.getErrorCode());

            return false;

        } finally {

            try {

                if(cn != null) {
                    cn.close();
                }

            } catch(SQLException e) {
                e.printStackTrace();
            }

        }

    }

    public static void main(String[] args) throws SQLException {

        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");

        Connection cn = DriverManager.getConnection(url, GymConnectionInfo.USER, GymConnectionInfo.PASSWORD);

        System.out.println("Connected to gym_db");

        cn.close();

        System.out.println("Correct details : ");
        tryConnect(url, GymConnectionInfo.USER, GymConnectionInfo.PASSWORD);

        System.out.println("Wrong password : ");
        tryConnect(url, GymConnectionInfo.USER, "wrong123");

        System.out.println("Wrong database : ");
        String url2 = GymConnectionInfo.buildUrl("localhost", 3306, "gym_dbx");

        tryConnect(url2, GymConnectionInfo.USER, GymConnectionInfo.PASSWORD);

    }
}
