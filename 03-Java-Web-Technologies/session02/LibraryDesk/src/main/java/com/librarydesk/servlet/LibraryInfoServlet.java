
package com.librarydesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class LibraryInfoServlet extends GenericServlet {

    int visitCount = 0;

    @Override
    public void init() throws ServletException {
        System.out.println("LibraryInfoServlet init");
    }

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        visitCount++;

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        LocalDate today = LocalDate.now();

        out.println("<html>");
        out.println("<head><title>Library Information</title></head>");
        out.println("<body>");

        out.println("<h1>Welcome to Sunshine Library</h1>");

        out.println("<h2>Opening Hours</h2>");
        out.println("<p>Monday to Saturday: 9 AM to 8 PM</p>");

        out.println("<h2>Today's Date</h2>");
        out.println("<p>" + today + "</p>");

        out.println("<h2>Visitor Count</h2>");
        out.println("<p>Visitor number " + visitCount + "</p>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    public void destroy() {
        System.out.println("LibraryInfoServlet destroy");
    }
}
