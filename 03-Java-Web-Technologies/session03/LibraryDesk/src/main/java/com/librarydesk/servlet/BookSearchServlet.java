
package com.librarydesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BookSearchServlet extends HttpServlet {

    String books[] = {
        "Java Programming",
        "Python Basics",
        "Advanced Java",
        "Web Technology",
        "Database Systems",
        "Core Java",
        "Computer Networks",
        "C Programming"
    };

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String keyword = request.getParameter("keyword");

        out.println("<html><body>");
        out.println("<h1>Book Search Results</h1>");

        if (keyword == null || keyword.trim().isEmpty()) {

            out.println("<p>Please type a keyword</p>");

        } else {

            boolean found = false;

            for (String book : books) {

                if (book.toLowerCase().contains(keyword.toLowerCase())) {

                    out.println("<p>" + book + "</p>");
                    found = true;
                }
            }

            if (!found) {
                out.println("<p>No books found</p>");
            }
        }

        out.println("</body></html>");
    }
}
