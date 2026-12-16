
package com;

public class GymConnectionInfo {

    public static final String USER = "root";
    public static final String PASSWORD = "Root@12345";

    public static String buildUrl(String host, int port, String dbName) {

        return "jdbc:mysql://" + host + ":" + port + "/" + dbName;

    }

    public static void main(String[] args) {

        String url1 = buildUrl("localhost", 3306, "gym_db");
        String url2 = buildUrl("127.0.0.1", 3307, "gym_test");

        System.out.println(url1);
        System.out.println(url2);

    }
}
