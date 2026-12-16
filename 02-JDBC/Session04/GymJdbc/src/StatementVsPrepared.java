
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StatementVsPrepared {

    static int deactivateUnsafe(String name) {

        Connection cn = null;
        Statement st = null;

        int result = 0;

        try {

            cn = GymDb.getConnection();

            st = cn.createStatement();

            String sql = "UPDATE members SET status = 'INACTIVE' WHERE full_name = '" + name + "'";

            result = st.executeUpdate(sql);

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            try {
                if (st != null) {
                    st.close();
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


    static int deactivateSafe(String name) {

        Connection cn = null;
        PreparedStatement ps = null;

        int result = 0;

        try {

            cn = GymDb.getConnection();

            String sql = "UPDATE members SET status = 'INACTIVE' WHERE full_name = ?";

            ps = cn.prepareStatement(sql);

            ps.setString(1, name);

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


    public static void main(String[] args) {

        System.out.println("Unsafe normal: " + deactivateUnsafe("Rahul Patel"));

        System.out.println("Safe normal: " + deactivateSafe("Amit Shah"));

        System.out.println("Unsafe SQL Injection: " + deactivateUnsafe("x' OR '1'='1"));

        System.out.println("Safe SQL Injection: " + deactivateSafe("x' OR '1'='1"));

    }

}
