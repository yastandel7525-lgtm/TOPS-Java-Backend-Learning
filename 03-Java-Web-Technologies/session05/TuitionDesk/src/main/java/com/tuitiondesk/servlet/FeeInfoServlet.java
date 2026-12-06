package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FeeInfoServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		
		PrintWriter out = resp.getWriter();
		
		String batchName = getServletConfig().getInitParameter("batchName");
		String batchTiming = getServletConfig().getInitParameter("batchTiming");
		String instituteName = getServletContext().getInitParameter("instituteName");
		String monthlyFee = getServletContext().getInitParameter("monthlyFee");
		Integer count = (Integer) getServletContext().getAttribute("receiptsIssued");

		if (count == null) {
		    count = 0;
		}
		
		  out.println("<html><body>");
	        out.println("<h1>Tuition Class Information</h1>");
	        out.println("<p>Batch Name: " + batchName + "</p>");
	        out.println("<p>Batch Timing: " + batchTiming + "</p>");
	        out.println("<p>Institute Name: " + instituteName + "</p>");

	        out.println("<p>Monthly Fee: ₹" + monthlyFee + "</p>");
	        out.println("<p>Receipts issued since server start: " + count + "</p>");
	        out.println("</body></html>");
	}
	
	
}