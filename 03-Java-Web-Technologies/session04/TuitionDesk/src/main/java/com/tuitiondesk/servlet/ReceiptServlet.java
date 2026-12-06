package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ReceiptServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        String studentName = req.getParameter("studentName");
        String monthsText = req.getParameter("months");

        String instituteName = getServletContext().getInitParameter("instituteName");
        String monthlyFee = getServletContext().getInitParameter("monthlyFee");

        out.println("<html><body>");
        out.println("<h1>Tuition Fee Receipt</h1>");

        int fee;

        try {
            if (monthlyFee == null) {
                throw new NumberFormatException();
            }

            fee = Integer.parseInt(monthlyFee);

        } catch (NumberFormatException e) {
            out.println("<p>Fee settings are incorrect, please contact the office</p>");
            out.println("</body></html>");
            return;
        }

        if (studentName == null || studentName.trim().isEmpty()) {
            out.println("<p>Please enter student name.</p>");
            out.println("</body></html>");
            return;
        }

        int months;

        try {
            months = Integer.parseInt(monthsText);

            if (months < 1 || months > 12) {
                out.println("<p>Months must be between 1 and 12.</p>");
                out.println("</body></html>");
                return;
            }

        } catch (NumberFormatException e) {
            out.println("<p>Please enter a valid whole number of months.</p>");
            out.println("</body></html>");
            return;
        }

        int totalFee = months * fee;

        Integer count = (Integer) getServletContext().getAttribute("receiptsIssued");

        if (count == null) {
            count = 0;
        }

        count++;

        getServletContext().setAttribute("receiptsIssued", count);

        out.println("<p>Institute Name: " + instituteName + "</p>");
        out.println("<p>Student Name: " + studentName + "</p>");
        out.println("<p>Months: " + months + "</p>");
        out.println("<p>Total Fee: ₹" + totalFee + "</p>");
        out.println("<p>Receipts issued since server start: " + count + "</p>");

        out.println("</body></html>");
    }
}
