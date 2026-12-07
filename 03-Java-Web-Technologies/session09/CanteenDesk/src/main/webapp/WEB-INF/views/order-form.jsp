
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Canteen Order Form</title>
</head>
<body>

    <h1>CanteenDesk Order Form</h1>

    <form action="${pageContext.request.contextPath}/order" method="post">

        <label for="studentName">Student Name:</label>
        <input type="text" id="studentName" name="studentName" required>

        <br><br>

        <label for="itemId">Select Food Item:</label>

        <select id="itemId" name="itemId">

            <%
                java.util.ArrayList<com.canteendesk.model.MenuItem> items =
                    (java.util.ArrayList<com.canteendesk.model.MenuItem>) request.getAttribute("items");

                for (com.canteendesk.model.MenuItem item : items) {
            %>

                <option value="<%= item.getItemId() %>">
                    <%= item.getName() %> - ₹<%= item.getPrice() %>
                </option>

            <%
                }
            %>

        </select>

        <br><br>

        <label for="quantity">Quantity:</label>
        <input type="number" id="quantity" name="quantity" required>

        <br><br>

        <input type="submit" value="Place Order">

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/menu">Back to Menu</a>

</body>
</html>
