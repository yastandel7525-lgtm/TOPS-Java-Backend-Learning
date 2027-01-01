
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import db.ConnectionPool;

public class MemberDaoJdbc implements MemberDao {

    ConnectionPool pool = ConnectionPool.getInstance();

    public void addMember(Member m) {

        Connection cn = pool.borrowConnection();
        PreparedStatement ps = null;

        try {

            ps = cn.prepareStatement(
                "INSERT INTO members (member_name, city, plan_months, fee) VALUES (?, ?, ?, ?)");

            ps.setString(1, m.getName());
            ps.setString(2, m.getCity());
            ps.setInt(3, m.getPlanMonths());
            ps.setDouble(4, m.getFee());

            ps.executeUpdate();

            System.out.println("Member added successfully");

        } catch (Exception e) {
            System.out.println(e);
        } finally {

            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e);
            }

            pool.returnConnection(cn);
        }
    }

    public ArrayList<Member> findAll() {

        ArrayList<Member> list = new ArrayList<Member>();

        Connection cn = pool.borrowConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            ps = cn.prepareStatement("SELECT * FROM members");

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                    rs.getInt("member_id"),
                    rs.getString("member_name"),
                    rs.getString("city"),
                    rs.getInt("plan_months"),
                    rs.getDouble("fee")
                );

                list.add(m);
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e);
            }

            pool.returnConnection(cn);
        }

        return list;
    }

    public ArrayList<Member> findByCity(String city) {

        ArrayList<Member> list = new ArrayList<Member>();

        Connection cn = pool.borrowConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            ps = cn.prepareStatement(
                "SELECT * FROM members WHERE city = ?");

            ps.setString(1, city);

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                    rs.getInt("member_id"),
                    rs.getString("member_name"),
                    rs.getString("city"),
                    rs.getInt("plan_months"),
                    rs.getDouble("fee")
                );

                list.add(m);
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e);
            }

            pool.returnConnection(cn);
        }

        return list;
    }
}
