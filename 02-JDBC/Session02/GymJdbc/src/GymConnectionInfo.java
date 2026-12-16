
public class GymConnectionInfo {

    static final String USER = "root";

    static final String PASSWORD = "Root@12345";

    static String buildUrl(String host, int port, String dbName) {

        return "jdbc:mysql://" + host + ":" + port + "/" + dbName;

    }

    public static void main(String[] args) {

        System.out.println(buildUrl("localhost", 3306, "gym_db"));

        System.out.println(buildUrl("127.0.0.1", 3307, "gym_test"));

    }

}
