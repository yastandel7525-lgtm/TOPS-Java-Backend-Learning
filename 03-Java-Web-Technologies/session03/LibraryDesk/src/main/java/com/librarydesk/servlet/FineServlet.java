
package com.librarydesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FineServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String daysText = request.getParameter("daysLate");
        String memberType = request.getParameter("memberType");

        out.println("<html><body>");
        out.println("<h1>Library Fine Details</h1>");

        try {
            int daysLate = Integer.parseInt(daysText);

            if (daysLate < 0) {
                out.println("<p>Days late cannot be negative.</p>");
            } else if (memberType == null) {
                out.println("<p>Please select member type.</p>");
            } else {

                int fine = 0;

                if (memberType.equals("student")) {
                    fine = daysLate * 2;
                } else if (memberType.equals("staff")) {
                    fine = daysLate * 5;
                }

                if (fine > 100) {
                    fine = 100;
                }

                out.println("<p>Days Late: " + daysLate + "</p>");
                out.println("<p>Member Type: " + memberType + "</p>");
                out.println("<p>Total Fine: ₹" + fine + "</p>");
            }

        } catch (NumberFormatException e) {
            out.println("<p>Please enter a valid number.</p>");
        }

        out.println("</body></html>");
    }
}
