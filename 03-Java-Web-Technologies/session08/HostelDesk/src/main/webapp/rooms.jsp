
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*" %>

<%!
    int pageViews = 0;

    public String rentLabel(String rent) {
        return "₹" + rent + " / month";
    }

    public void jspInit() {
        System.out.println("HostelDesk rooms.jsp initialized");
    }

    public void jspDestroy() {
        System.out.println("HostelDesk rooms.jsp destroyed");
    }
%>

<%
    pageViews++;

    String rooms[][] = {
        {"101", "Single", "4500", "Vacant"},
        {"102", "Double", "3500", "Vacant"},
        {"103", "Triple", "3000", "Occupied"},
        {"104", "Single", "4500", "Occupied"},
        {"105", "Double", "3500", "Vacant"},
        {"106", "Triple", "3000", "Occupied"}
    };
%>

<!DOCTYPE html>
<html>
<head>
    <title>Hostel Room Details</title>
</head>
<body>

    <jsp:include page="header.jsp" />

    <h1>Hostel Room Details</h1>

    <table border="1" cellpadding="10">

        <tr>
            <th>Room Number</th>
            <th>Room Type</th>
            <th>Monthly Rent</th>
            <th>Status</th>
        </tr>

        <%
            int vacantRooms = 0;

            for (int i = 0; i < rooms.length; i++) {

                String rowColor;

                if (rooms[i][3].equals("Vacant")) {
                    rowColor = "lightgreen";
                    vacantRooms++;
                } else {
                    rowColor = "lightcoral";
                }
        %>

        <tr bgcolor="<%= rowColor %>">

            <td><%= rooms[i][0] %></td>

            <td><%= rooms[i][1] %></td>

            <td><%= rentLabel(rooms[i][2]) %></td>

            <td><%= rooms[i][3] %></td>

        </tr>

        <%
            }
        %>

    </table>

    <h3>Vacant rooms: <%= vacantRooms %> of 6</h3>

    <h3>Page views: <%= pageViews %></h3>

    <br>

    <a href="index.jsp">Back to Home</a>

    <jsp:include page="footer.jsp" />

</body>
</html>
