
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PayFeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String studentName = req.getParameter("studentName");
        String monthsText = req.getParameter("months");

        int months;

        try {
            months = Integer.parseInt(monthsText);

            if (studentName == null || studentName.trim().isEmpty()
                    || months < 1 || months > 12) {

                req.setAttribute("errorMessage",
                        "Please enter a valid student name and months between 1 and 12.");

                req.getRequestDispatcher("/payment-error").forward(req, resp);
                return;
            }

        } catch (NumberFormatException e) {

            req.setAttribute("errorMessage",
                    "Please enter a valid whole number of months.");

            req.getRequestDispatcher("/payment-error").forward(req, resp);
            return;
        }

        String encodedName = URLEncoder.encode(studentName, StandardCharsets.UTF_8);

        String url = req.getContextPath() + "/receipt?studentName="
                + encodedName + "&months=" + monthsText;

        resp.sendRedirect(url);
    }
}

