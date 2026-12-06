
package com.librarydesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class IssueRequestServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String memberName = request.getParameter("memberName");
        String bookId = request.getParameter("bookId");
        String daysText = request.getParameter("days");

        out.println("<html><body>");
        out.println("<h1>Book Issue Details</h1>");

        try {

            int days = Integer.parseInt(daysText);

            if (days < 1 || days > 14) {

                out.println("<p>Days must be between 1 and 14</p>");

            } else {

                LocalDate dueDate = LocalDate.now().plusDays(days);

                out.println("<p>Member Name: " + memberName + "</p>");
                out.println("<p>Book ID: " + bookId + "</p>");
                out.println("<p>Due Date: " + dueDate + "</p>");
            }

        } catch (NumberFormatException e) {

            out.println("<p>Days must be a valid number</p>");
        }

        out.println("</body></html>");
    }
}
