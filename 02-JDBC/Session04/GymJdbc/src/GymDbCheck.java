
import java.sql.Connection;
import java.sql.SQLException;

public class GymDbCheck {

    public static void main(String[] args) throws SQLException {

        Connection cn = GymDb.getConnection();

        System.out.println(cn.getCatalog());

        System.out.println(cn.isValid(2));

        cn.close();

        System.out.println(cn.isClosed());

    }

}
