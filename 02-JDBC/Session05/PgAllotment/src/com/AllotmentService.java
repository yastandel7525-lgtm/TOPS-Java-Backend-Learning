
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AllotmentService {

    static boolean allotRoom(String fullName, String homeCity, String roomNo) {

        Connection cn = null;
        PreparedStatement ps = null;
        PreparedStatement ps2 = null;

        try {

            cn = PgDb.getConnection();

            cn.setAutoCommit(false);

            ps = cn.prepareStatement("update rooms set occupied = occupied + 1 where room_no = ? and occupied < capacity");

            ps.setString(1, roomNo);

            int i = ps.executeUpdate();

            if(i == 0) {

                cn.rollback();
                return false;

            }

            ps2 = cn.prepareStatement("insert into residents(full_name,home_city,room_no) values(?,?,?)");

            ps2.setString(1, fullName);
            ps2.setString(2, homeCity);
            ps2.setString(3, roomNo);

            ps2.executeUpdate();

            cn.commit();

            return true;

        } catch(SQLException e) {

            try {
                if(cn != null) {
                    cn.rollback();
                }
            } catch(SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println(e.getMessage());

            return false;

        } finally {

            try {

                if(ps != null) {
                    ps.close();
                }

                if(ps2 != null) {
                    ps2.close();
                }

                if(cn != null) {
                    cn.close();
                }

            } catch(SQLException e) {
                e.printStackTrace();
            }

        }

    }


    static void showOccupied(String roomNo) {

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            cn = PgDb.getConnection();

            ps = cn.prepareStatement("select occupied from rooms where room_no=?");

            ps.setString(1, roomNo);

            rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("Occupied in " + roomNo + " : " + rs.getInt(1));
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

    }


    public static void main(String[] args) {

        boolean b;

        b = allotRoom("Rahul Patel", "Surat", "R101");
        System.out.println("First allotment : " + b);

        b = allotRoom("Amit Shah", "Valsad", "R101");
        System.out.println("Second allotment : " + b);

        b = allotRoom("Priya Shah", "Mumbai", "R101");
        System.out.println("Third allotment : " + b);

        b = allotRoom("Neha Patel", "Ahmedabad", "R999");
        System.out.println("Wrong room allotment : " + b);

        showOccupied("R102");

        String name = "1234567890123456789012345678901234567890123456789012345678901234567890";

        b = allotRoom(name, "Surat", "R102");

        System.out.println("Long name allotment : " + b);

        showOccupied("R102");

    }

}
