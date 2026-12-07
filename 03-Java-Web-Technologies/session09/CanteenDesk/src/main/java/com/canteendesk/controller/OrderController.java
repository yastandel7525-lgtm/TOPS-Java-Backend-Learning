
package com.canteendesk.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.canteendesk.model.MenuData;
import com.canteendesk.model.MenuItem;
import com.canteendesk.model.OrderLine;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order")
public class OrderController extends HttpServlet {

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<MenuItem> items = MenuData.getAllItems();

        request.setAttribute("items", items);

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/order-form.jsp");

        rd.forward(request, response);
    }

  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentName = request.getParameter("studentName");
        int itemId = Integer.parseInt(request.getParameter("itemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        MenuItem item = MenuData.findById(itemId);

        OrderLine order = new OrderLine();

        order.setStudentName(studentName);
        order.setItemName(item.getName());
        order.setQuantity(quantity);
        order.setUnitPrice(item.getPrice());

        request.setAttribute("order", order);

        RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/order-summary.jsp");

        rd.forward(request, response);
    }
}
