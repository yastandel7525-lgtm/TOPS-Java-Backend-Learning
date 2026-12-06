
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        String parentName = (String) session.getAttribute("parentName");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        String aprilURL = resp.encodeURL(
                req.getContextPath() + "/add-month?month=April");

        String mayURL = resp.encodeURL(
                req.getContextPath() + "/add-month?month=May");

        String juneURL = resp.encodeURL(
                req.getContextPath() + "/add-month?month=June");

        String basketURL = resp.encodeURL(
                req.getContextPath() + "/basket");

        out.println("<html><body>");

        out.println("<h1>Parent Dashboard</h1>");

        out.println("<h2>Welcome, " + parentName + "</h2>");

        out.println("<h2>Select Fee Months</h2>");

        out.println("<p><a href='" + aprilURL + "'>Add April</a></p>");

        out.println("<p><a href='" + mayURL + "'>Add May</a></p>");

        out.println("<p><a href='" + juneURL + "'>Add June</a></p>");

        out.println("<h2>Fee Basket</h2>");

        out.println("<a href='" + basketURL + "'>View Basket</a>");

        out.println("<p><a href='" + req.getContextPath() + "/logout'>Logout</a></p>");

        out.println("</body></html>");
    }
}

