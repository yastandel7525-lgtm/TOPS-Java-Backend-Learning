
package com.tuitiondesk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginPageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String savedUser = "";

        Cookie[] cookies = req.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if (cookie.getName().equals("savedUser")) {
                    savedUser = cookie.getValue();
                    break;
                }
            }
        }

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h1>Sunshine Tuition Classes</h1>");
        out.println("<h2>Parent Login</h2>");

        out.println("<form action='login' method='post'>");

        out.println("<label for='username'>Username:</label>");
        out.println("<input type='text' id='username' name='username' value='" 
                + savedUser + "' required>");

        out.println("<br><br>");

        out.println("<label for='pin'>PIN:</label>");
        out.println("<input type='password' id='pin' name='pin' required>");

        out.println("<br><br>");

        out.println("<input type='checkbox' id='remember' name='remember' value='yes'>");
        out.println("<label for='remember'>Remember my username</label>");

        out.println("<br><br>");

        out.println("<input type='submit' value='Login'>");

        out.println("</form>");

        out.println("</body></html>");
    }
}
