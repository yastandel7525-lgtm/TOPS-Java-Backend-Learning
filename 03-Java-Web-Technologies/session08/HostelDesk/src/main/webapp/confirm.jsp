
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Hostel Allotment Confirmation</title>
</head>
<body>

    <jsp:include page="header.jsp" />

    <h1>Hostel Allotment Confirmation</h1>

    <p>Student Name: ${empty param.studentName ? "Guest" : param.studentName}</p>

    <p>Room Number: ${param.roomNo}</p>

    <p>Total Rent: ₹${param.months * 4500}</p>

    <br>

    <a href="${pageContext.request.contextPath}/rooms.jsp">View Hostel Rooms</a>

    <br><br>

    <a href="index.jsp">Back to Home</a>

    <jsp:include page="footer.jsp" />

</body>
</html>
