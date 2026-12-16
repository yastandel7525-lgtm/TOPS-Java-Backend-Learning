
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BulkAllotment {

    static int getCount() {

        int i = 0;

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            cn = PgDb.getConnection();

            ps = cn.prepareStatement("select count(*) from residents");

            rs = ps.executeQuery();

            if(rs.next()) {
                i = rs.getInt(1);
            }

        } catch(SQLException e) {
            e.printStackTrace();
        } finally {

            try {
                if(rs != null) {
                    rs.close();
                }
                if(ps != null) {
                    ps.close();
                }
                if(cn != null) {
                    cn.close();
                }
            } catch(SQLException e) {
                e.printStackTrace();
            }

        }

        return i;
    }


    static void insertResidents(boolean b) {

        Connection cn = null;
        PreparedStatement ps = null;

        String name[] = {
            "Karan Patel",
            "Pooja Shah",
            "Rohit Mehta",
            "Anjali Desai",
            "Vikas Shah",
            "Sneha Patel"
        };

        String city[] = {
            "Surat",
            "Valsad",
            "Mumbai",
            "Ahmedabad",
            "Vadodara",
            "Surat"
        };

        String room[] = {
            "R101",
            "R101",
            "R102",
            "R102",
            "R103",
            "R103"
        };

        System.out.println("Before insert : " + getCount());

        try {

            cn = PgDb.getConnection();

            cn.setAutoCommit(false);

            ps = cn.prepareStatement("insert into residents(full_name,home_city,room_no) values(?,?,?)");

            for(int i=0; i<name.length; i++) {

                ps.setString(1, name[i]);
                ps.setString(2, city[i]);
                ps.setString(3, room[i]);

                ps.addBatch();

            }

            if(b == true) {

                ps.setString(1, "1234567890123456789012345678901234567890123456789012345678901234567890");
                ps.setString(2, "Surat");
                ps.setString(3, "R104");

                ps.addBatch();

            }

            int a[] = ps.executeBatch();

            cn.commit();

            System.out.println("Rows inserted : " + a.length);

        } catch(SQLException e) {

            try {

                if(cn != null) {
                    cn.rollback();
                }

            } catch(SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Batch failed");
            System.out.println(e.getMessage());

        } finally {

            try {

                if(ps != null) {
                    ps.close();
                }

                if(cn != null) {
                    cn.close();
                }

            } catch(SQLException e) {
                e.printStackTrace();
            }

        }

        System.out.println("After insert : " + getCount());
        System.out.println();

    }


    public static void main(String[] args) {

        System.out.println("Valid batch");

        insertResidents(false);

        System.out.println("Invalid batch");

        insertResidents(true);

    }

}
