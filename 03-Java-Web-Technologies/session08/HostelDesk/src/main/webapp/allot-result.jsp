
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Allotment Result</title>
</head>
<body>

    <jsp:include page="header.jsp" />

    <jsp:useBean id="allotment" class="com.hosteldesk.model.AllotmentBean" scope="request" />

    <jsp:setProperty name="allotment" property="*" />

    <h1>Hostel Allotment Result</h1>

    <p>Student Name: ${allotment.studentName}</p>

    <p>Room Number: ${allotment.roomNo}</p>

    <p>Number of Months: ${allotment.months}</p>

    <p>Total Rent: ₹${allotment.totalRent}</p>

    <br>

    <a href="rooms.jsp">View Hostel Rooms</a>

    <br><br>

    <a href="index.jsp">Back to Home</a>

    <jsp:include page="footer.jsp" />

</body>
</html>
