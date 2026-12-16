
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoomLoader {

    public static void main(String[] args) {

        Connection cn = null;
        PreparedStatement ps = null;

        String room[] = {"R101", "R102", "R103", "R104", "R201", "R202", "R203", "R204"};

        int capacity[] = {2, 2, 3, 3, 2, 2, 3, 3};

        double rent[] = {4000, 4500, 5000, 5500, 6000, 6500, 7000, 7500};

        try {

            cn = PgDb.getConnection();

            ps = cn.prepareStatement("insert into rooms values(?,?,?,?)");

            for(int i=0; i<room.length; i++) {

                ps.setString(1, room[i]);
                ps.setInt(2, capacity[i]);
                ps.setInt(3, 0);
                ps.setDouble(4, rent[i]);

                ps.addBatch();

            }

            int a[] = ps.executeBatch();

            System.out.println("Total rooms inserted : " + a.length);

        } catch(SQLException e) {
            e.printStackTrace();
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

    }

}
