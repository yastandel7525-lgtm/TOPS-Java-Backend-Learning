
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AddMonthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        String month = req.getParameter("month");

        ArrayList<String> months =
                (ArrayList<String>) session.getAttribute("months");

        if (months == null) {
            months = new ArrayList<String>();
        }

        if (month != null && !months.contains(month)) {
            months.add(month);
        }

        session.setAttribute("months", months);

        resp.sendRedirect(resp.encodeRedirectURL(
                req.getContextPath() + "/basket"));
    }
}
