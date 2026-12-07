
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Canteen Menu</title>
</head>
<body>

    <h1>CanteenDesk Menu</h1>

    <h2>Category: ${category}</h2>

    <h3>Select Category</h3>

    <a href="${pageContext.request.contextPath}/menu">All Items</a> |
    <a href="${pageContext.request.contextPath}/menu?category=Snacks">Snacks</a> |
    <a href="${pageContext.request.contextPath}/menu?category=South%20Indian">South Indian</a> |
    <a href="${pageContext.request.contextPath}/menu?category=Fast%20Food">Fast Food</a> |
    <a href="${pageContext.request.contextPath}/menu?category=Drinks">Drinks</a>

    <br><br>

    <%
        java.util.ArrayList<com.canteendesk.model.MenuItem> items =
            (java.util.ArrayList<com.canteendesk.model.MenuItem>) request.getAttribute("items");

        if (items.size() == 0) {
    %>

        <h3>No items found</h3>

    <%
        } else {
    %>

        <table border="1" cellpadding="10">

            <tr>
                <th>Item ID</th>
                <th>Item Name</th>
                <th>Category</th>
                <th>Price</th>
                <th>Action</th>
            </tr>

            <%
                for (com.canteendesk.model.MenuItem item : items) {
            %>

            <tr>
                <td><%= item.getItemId() %></td>
                <td><%= item.getName() %></td>
                <td><%= item.getCategory() %></td>
                <td>₹<%= item.getPrice() %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/order">Order</a>
                </td>
            </tr>

            <%
                }
            %>

        </table>

    <%
        }
    %>

    <br>

    <a href="${pageContext.request.contextPath}/order">Go to Order Form</a>

</body>
</html>
