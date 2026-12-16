
package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;

public class StatementVsPrepared {

    static int deactivateUnsafe(String name) {

        int i = 0;

        try {

            Connection cn = GymDb.getConnection();

            Statement st = cn.createStatement();

            i = st.executeUpdate("update members set status='INACTIVE' where full_name='" + name + "'");

            cn.close();

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return i;
    }

    static int deactivateSafe(String name) {

        int i = 0;

        try {

            Connection cn = GymDb.getConnection();

            PreparedStatement ps = cn.prepareStatement("update members set status='INACTIVE' where full_name=?");

            ps.setString(1, name);

            i = ps.executeUpdate();

            cn.close();

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return i;
    }

    public static void main(String[] args) {

        int i;

        i = deactivateUnsafe("Rahul Patel");
        System.out.println("Unsafe normal name : " + i);

        i = deactivateSafe("Rahul Patel");
        System.out.println("Safe normal name : " + i);

        i = deactivateUnsafe("x' OR '1'='1");
        System.out.println("Unsafe injection : " + i);

        i = deactivateSafe("x' OR '1'='1");
        System.out.println("Safe injection : " + i);

    }
}