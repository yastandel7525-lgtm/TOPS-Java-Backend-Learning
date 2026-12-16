
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberReport {

    public static void main(String[] args) {

        System.out.println("********** FITLIFE GYM **********");
        System.out.println("         MEMBER REPORT");
        System.out.println();

        int page = 1;

        while(true) {

            ArrayList<Member> list = MemberOps.getMembersPage(page, 5, "monthly_fee");

            if(list.size() == 0) {
                break;
            }

            System.out.println("Page : " + page);

            for(Member m : list) {
                System.out.println(m);
            }

            System.out.println();

            page++;

        }


        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("select count(*), sum(monthly_fee) from members");

            rs = ps.executeQuery();

            if(rs.next()) {

                int total = rs.getInt(1);
                double amount = rs.getDouble(2);

                System.out.println("Total members: " + total + ", Monthly fee total: ₹" + amount);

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

}
