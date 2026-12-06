
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class BasketServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        ArrayList<String> months =
                (ArrayList<String>) session.getAttribute("months");

        if (months == null) {
            months = new ArrayList<String>();
        }

        int totalFee = months.size() * 2500;

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h1>Parent Fee Basket</h1>");

        out.println("<h2>Selected Months</h2>");

        if (months.isEmpty()) {

            out.println("<p>No months added yet.</p>");

        } else {

            out.println("<ul>");

            for (String month : months) {
                out.println("<li>" + month + "</li>");
            }

            out.println("</ul>");
        }

        out.println("<h2>Total Fee: ₹" + totalFee + "</h2>");

        out.println("</body></html>");
    }
}
