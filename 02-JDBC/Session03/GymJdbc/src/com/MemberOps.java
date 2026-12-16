
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberOps {

    static int addMember(String fullName, String city, String plan, double monthlyFee) {

        int i = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("insert into members(full_name,city,plan,monthly_fee) values(?,?,?,?)");

            ps.setString(1, fullName);
            ps.setString(2, city);
            ps.setString(3, plan);
            ps.setDouble(4, monthlyFee);

            i = ps.executeUpdate();

        } catch (SQLException e) {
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

        return i;
    }

    static int renewPlan(int memberId, String newPlan, double newFee) {

        int i = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("update members set plan=?, monthly_fee=? where member_id=?");

            ps.setString(1, newPlan);
            ps.setDouble(2, newFee);
            ps.setInt(3, memberId);

            i = ps.executeUpdate();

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

        return i;
    }

    static int deleteMember(int memberId) {

        int i = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("delete from members where member_id=?");

            ps.setInt(1, memberId);

            i = ps.executeUpdate();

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

        return i;
    }

    public static void main(String[] args) {

        int i = addMember("Jay Patel", "Surat", "MONTHLY", 1000);
        System.out.println("Member added : " + i);

        i = addMember("Riya Shah", "Valsad", "QUARTERLY", 1500);
        System.out.println("Member added : " + i);

        i = addMember("Aman Desai", "Mumbai", "ANNUAL", 2500);
        System.out.println("Member added : " + i);

        i = renewPlan(2, "ANNUAL", 2500);

        if(i > 0) {
            System.out.println("Plan renewed");
        }

        i = renewPlan(999, "MONTHLY", 1000);

        if(i == 0) {
            System.out.println("No member found with id 999");
        }

        i = deleteMember(10);

        if(i > 0) {
            System.out.println("Member deleted with id 10");
        }

        i = deleteMember(999);

        if(i == 0) {
            System.out.println("No member found with id 999");
        }

    }
}
