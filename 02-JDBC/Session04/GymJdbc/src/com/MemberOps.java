
package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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


    static void showMembersByCity(String city) {

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        boolean b = false;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("select member_id, full_name, plan, monthly_fee from members where city=?");

            ps.setString(1, city);

            rs = ps.executeQuery();

            System.out.printf("%-10s %-20s %-15s %-12s%n", "ID", "Name", "Plan", "Fee");

            while(rs.next()) {

                b = true;

                System.out.printf("%-10d %-20s %-15s %-12.2f%n",
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee"));

            }

            if(b == false) {
                System.out.println("No members found in " + city);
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


    static ArrayList<Member> getAllMembers() {

        ArrayList<Member> list = new ArrayList<Member>();

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            cn = GymDb.getConnection();

            ps = cn.prepareStatement("select * from members order by full_name");

            rs = ps.executeQuery();

            while(rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee")
                );

                list.add(m);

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

        return list;
    }


    static ArrayList<Member> getMembersPage(int pageNumber, int pageSize, String sortColumn) {

        ArrayList<Member> list = new ArrayList<Member>();

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        int offset = (pageNumber - 1) * pageSize;

        if(sortColumn.equals("full_name")) {
            sortColumn = "full_name";
        }
        else if(sortColumn.equals("city")) {
            sortColumn = "city";
        }
        else if(sortColumn.equals("monthly_fee")) {
            sortColumn = "monthly_fee";
        }
        else {
            sortColumn = "member_id";
        }

        try {

            cn = GymDb.getConnection();

            String sql = "select * from members order by " + sortColumn + " limit ? offset ?";

            ps = cn.prepareStatement(sql);

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            rs = ps.executeQuery();

            while(rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee")
                );

                list.add(m);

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

        return list;
    }


    public static void main(String[] args) {

        System.out.println("Members from Surat");

        showMembersByCity("Surat");

        System.out.println();

        showMembersByCity("Shimla");


        System.out.println();
        System.out.println("All Members");

        ArrayList<Member> list = getAllMembers();

        System.out.println("Total members : " + list.size());

        for(Member m : list) {
            System.out.println(m);
        }


        System.out.println();
        System.out.println("Page 1");

        ArrayList<Member> list1 = getMembersPage(1, 4, "monthly_fee");

        for(Member m : list1) {
            System.out.println(m);
        }


        System.out.println();
        System.out.println("Page 2");

        ArrayList<Member> list2 = getMembersPage(2, 4, "monthly_fee");

        for(Member m : list2) {
            System.out.println(m);
        }


        System.out.println();
        System.out.println("Wrong sort column");

        ArrayList<Member> list3 = getMembersPage(1, 4, "password");

        for(Member m : list3) {
            System.out.println(m);
        }

    }

}
