
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.util.HashMap;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String pin = req.getParameter("pin");

        HashMap<String, String> parents = new HashMap<String, String>();

        parents.put("riya", "1234");
        parents.put("aarav", "2345");
        parents.put("neha", "3456");

        if (parents.containsKey(username) && parents.get(username).equals(pin)) {

            HttpSession session = req.getSession();
            
            session.setMaxInactiveInterval(1800);
            
            session.setAttribute("parentName", username);

            String remember = req.getParameter("remember");

            if ("yes".equals(remember)) {

                Cookie cookie = new Cookie("savedUser", username);

                cookie.setMaxAge(7 * 24 * 60 * 60);

                cookie.setPath(req.getContextPath());

                resp.addCookie(cookie);
            }

            resp.sendRedirect(req.getContextPath() + "/dashboard");

        } else {

            resp.setContentType("text/html");

            resp.getWriter().println("<h2>Invalid username or PIN</h2>");
            resp.getWriter().println("<a href='login.html'>Try Again</a>");

        }
    }
}
