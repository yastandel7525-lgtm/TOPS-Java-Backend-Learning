
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberOps {

    static int addMember(String fullName, String city, String plan, double monthlyFee) {

        Connection cn = null;
        PreparedStatement ps = null;

        int result = 0;

        try {

            cn = GymDb.getConnection();

            String sql = "INSERT INTO members (full_name, city, plan, monthly_fee) VALUES (?, ?, ?, ?)";

            ps = cn.prepareStatement(sql);

            ps.setString(1, fullName);
            ps.setString(2, city);
            ps.setString(3, plan);
            ps.setDouble(4, monthlyFee);

            result = ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

        return result;
    }


    static int renewPlan(int memberId, String newPlan, double newFee) {

        Connection cn = null;
        PreparedStatement ps = null;

        int result = 0;

        try {

            cn = GymDb.getConnection();

            String sql = "UPDATE members SET plan = ?, monthly_fee = ? WHERE member_id = ?";

            ps = cn.prepareStatement(sql);

            ps.setString(1, newPlan);
            ps.setDouble(2, newFee);
            ps.setInt(3, memberId);

            result = ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

        return result;
    }


    static int deleteMember(int memberId) {

        Connection cn = null;
        PreparedStatement ps = null;

        int result = 0;

        try {

            cn = GymDb.getConnection();

            String sql = "DELETE FROM members WHERE member_id = ?";

            ps = cn.prepareStatement(sql);

            ps.setInt(1, memberId);

            result = ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

        return result;
    }


    static void showMembersByCity(String city) {

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        boolean found = false;

        try {

            cn = GymDb.getConnection();

            String sql = "SELECT member_id, full_name, plan, monthly_fee FROM members WHERE city = ?";

            ps = cn.prepareStatement(sql);

            ps.setString(1, city);

            rs = ps.executeQuery();

            System.out.printf("%-10s %-20s %-15s %-10s%n",
                    "ID", "Name", "Plan", "Fee");

            while (rs.next()) {

                found = true;

                System.out.printf("%-10d %-20s %-15s %-10.2f%n",
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee"));

            }

            if (found == false) {
                System.out.println("No members found in " + city);
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

    }


    static ArrayList<Member> getAllMembers() {

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<Member> list = new ArrayList<Member>();

        try {

            cn = GymDb.getConnection();

            String sql = "SELECT * FROM members ORDER BY full_name";

            ps = cn.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee"));

                list.add(m);

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

        return list;
    }


    static ArrayList<Member> getMembersPage(int pageNumber, int pageSize, String sortColumn) {

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<Member> list = new ArrayList<Member>();

        try {

            cn = GymDb.getConnection();

            String sort = "member_id";

            if (sortColumn.equals("full_name")) {
                sort = "full_name";
            } else if (sortColumn.equals("city")) {
                sort = "city";
            } else if (sortColumn.equals("monthly_fee")) {
                sort = "monthly_fee";
            }

            String sql = "SELECT * FROM members ORDER BY " + sort + " LIMIT ? OFFSET ?";

            ps = cn.prepareStatement(sql);

            int offset = (pageNumber - 1) * pageSize;

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee"));

                list.add(m);

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        }

        return list;
    }


    public static void main(String[] args) {

        showMembersByCity("Surat");

        showMembersByCity("Shimla");


        ArrayList<Member> list = getAllMembers();

        System.out.println("Total members: " + list.size());

        for (Member m : list) {
            System.out.println(m);
        }


        ArrayList<Member> page1 = getMembersPage(1, 4, "monthly_fee");

        System.out.println("Page 1:");

        for (Member m : page1) {
            System.out.println(m);
        }


        ArrayList<Member> page2 = getMembersPage(2, 4, "monthly_fee");

        System.out.println("Page 2:");

        for (Member m : page2) {
            System.out.println(m);
        }


        ArrayList<Member> page3 = getMembersPage(1, 4, "password");

        System.out.println("Wrong sort column:");

        for (Member m : page3) {
            System.out.println(m);
        }

    }

}
