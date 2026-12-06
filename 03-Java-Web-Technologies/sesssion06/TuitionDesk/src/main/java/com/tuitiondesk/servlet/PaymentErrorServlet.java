package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PaymentErrorServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	resp.setContentType("text/html");
	
	PrintWriter out = resp.getWriter();

    String errorMessage = (String) req.getAttribute("errorMessage");

    out.println("<html><body>");
    out.println("<h1>Payment Error</h1>");
    out.println("<p>" + errorMessage + "</p>");
    out.println("<a href='pay-fee.html'>Go Back to Payment Page</a>");
    out.println("</body></html>");
}
}