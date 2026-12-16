
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberReport {

    public static void main(String[] args) {

        System.out.println("FITLIFE GYM MEMBER REPORT");
        System.out.println("----------------------------");

        int page = 1;

        while (true) {

            ArrayList<Member> list = MemberOps.getMembersPage(page, 5, "monthly_fee");

            if (list.isEmpty()) {
                break;
            }

            for (Member m : list) {
                System.out.println(m);
            }

            page++;

        }

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            cn = GymDb.getConnection();

            String sql = "SELECT COUNT(*), SUM(monthly_fee) FROM members";

            ps = cn.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {

                int total = rs.getInt(1);
                double fee = rs.getDouble(2);

                System.out.println("----------------------------");

                System.out.println("Total members: " + total + ", Monthly fee total: Rs. " + fee);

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

}
