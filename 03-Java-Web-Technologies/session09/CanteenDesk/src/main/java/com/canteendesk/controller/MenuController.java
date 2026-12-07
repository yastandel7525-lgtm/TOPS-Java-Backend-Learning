
package com.canteendesk.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.canteendesk.model.MenuData;
import com.canteendesk.model.MenuItem;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String category = request.getParameter("category");

        ArrayList<MenuItem> items;

        if (category == null || category.trim().isEmpty()) {

            items = MenuData.getAllItems();

            category = "All items";

        } else {

            items = MenuData.getByCategory(category);
        }

        request.setAttribute("items", items);
        request.setAttribute("category", category);

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/menu.jsp");

        rd.forward(request, response);
    }
}
