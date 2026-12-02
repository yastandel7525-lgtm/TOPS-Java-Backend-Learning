
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Student;

public class StudentDao
{
    Connection cn = null;

    public StudentDao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager
                    .getConnection("jdbc:mysql://localhost:3306/Sony_Practice_Hub","root","Root@12345");
        } catch (ClassNotFoundException | SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public int createStudent(Student s) {
        int i=0;
        try {
            PreparedStatement ps =
                    cn.prepareStatement("insert into student values(?,?,?,?,?,?)");

            ps.setInt(1, 0);
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPhone());
            ps.setString(5, s.getCourse());
            ps.setDouble(6, s.getFees());

            i = ps.executeUpdate();

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return i;
    }
}
