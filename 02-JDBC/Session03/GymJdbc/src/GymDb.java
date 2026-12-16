
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymDb {

    public static Connection getConnection() throws SQLException {

        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");

        Connection cn = DriverManager.getConnection(url,
                GymConnectionInfo.USER,
                GymConnectionInfo.PASSWORD);

        return cn;

    }

}
