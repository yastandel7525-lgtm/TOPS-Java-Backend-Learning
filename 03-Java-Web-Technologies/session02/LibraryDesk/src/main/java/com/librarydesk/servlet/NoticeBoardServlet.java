
package com.librarydesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class NoticeBoardServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Library Notice Board</title></head>");
        out.println("<body>");

        out.println("<h1>Sunshine Library Notice Board</h1>");

        out.println("<ol>");
        out.println("<li>New Java books are available from 10 December.</li>");
        out.println("<li>Library will remain closed on 25 December.</li>");
        out.println("<li>Please return all issued books before 31 December.</li>");
        out.println("</ol>");

        out.println("</body>");
        out.println("</html>");
    }
}
