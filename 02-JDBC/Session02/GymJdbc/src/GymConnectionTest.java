import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {

    static boolean tryConnect(String url, String user, String password) {

        Connection cn = null;

        try {

            cn = DriverManager.getConnection(url, user, password);

            return true;

        } catch (SQLException e) {

            System.out.println("Connection failed: " + e.getMessage()
                    + " SQLState: " + e.getSQLState()
                    + " ErrorCode: " + e.getErrorCode());

            return false;

        } finally {

            try {

                if (cn != null) {
                    cn.close();
                }

            } catch (SQLException e) {

                System.out.println(e.getMessage());

            }

        }

    }

    public static void main(String[] args) throws SQLException {

        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");

        if (tryConnect(url, GymConnectionInfo.USER, GymConnectionInfo.PASSWORD)) {
            System.out.println("Connected to gym_db");
        }

        tryConnect(url, GymConnectionInfo.USER, "wrongpassword");

        String url2 = GymConnectionInfo.buildUrl("localhost", 3306, "gym_dbx");

        tryConnect(url2, GymConnectionInfo.USER, GymConnectionInfo.PASSWORD);

    }

}
