
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Summary</title>
</head>
<body>

    <h1>CanteenDesk Order Summary</h1>

    <p>Student Name: ${order.studentName}</p>

    <p>Item Name: ${order.itemName}</p>

    <p>Quantity: ${order.quantity}</p>

    <p>Unit Price: ₹${order.unitPrice}</p>

    <p>Line Total: ₹${order.lineTotal}</p>

    <p>GST (5%): ₹${order.gst}</p>

    <h2>Grand Total: ₹${order.grandTotal}</h2>

    <br>

    <a href="${pageContext.request.contextPath}/menu">Back to Menu</a>

    <br><br>

    <a href="${pageContext.request.contextPath}/order">Place Another Order</a>

</body>
</html>
