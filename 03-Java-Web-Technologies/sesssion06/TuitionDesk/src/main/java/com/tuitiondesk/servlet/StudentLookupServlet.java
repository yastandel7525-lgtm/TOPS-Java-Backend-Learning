
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class StudentLookupServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String rollNo = req.getParameter("rollNo");

        HashMap<String, String> students = new HashMap<String, String>();

        students.put("101", "Riya Shah");
        students.put("102", "Aarav Patel");
        students.put("103", "Neha Desai");
        students.put("104", "Rahul Mehta");
        students.put("105", "Priya Shah");

        String studentName = students.get(rollNo);

        if (studentName != null) {

            resp.setContentType("text/html");

            PrintWriter out = resp.getWriter();

            out.println("<html><body>");
            out.println("<h1>Student Details</h1>");
            out.println("<p>Roll Number: " + rollNo + "</p>");
            out.println("<p>Student Name: " + studentName + "</p>");
            out.println("</body></html>");

        } else {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "No student with this roll number");
        }
    }
}
