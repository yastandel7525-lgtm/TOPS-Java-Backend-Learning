
package controller;

import java.io.IOException;

import dao.StudentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet("/reg")
public class RegistrationController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String course = req.getParameter("course");
        double fees = Double.parseDouble(req.getParameter("fees"));

        Student s = new Student();

        s.setName(name);
        s.setEmail(email);
        s.setPhone(phone);
        s.setCourse(course);
        s.setFees(fees);

        StudentDao dao = new StudentDao();
        int i = dao.createStudent(s);

        if(i>0)
        {
            req.setAttribute("success", "Student registered successfully");
            req.getRequestDispatcher("index.jsp").forward(req, resp);
        }
    }
}
