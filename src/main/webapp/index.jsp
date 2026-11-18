<%@ page import="model.Passenger" %>
<%@ include file="passengerNav.jsp" %>

<%
Passenger p = (Passenger) session.getAttribute("passenger");
%>

<!DOCTYPE html>
<html>
<head>
<title>Airport System</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>

<body>

<div class="container text-center" style="margin-top:80px;">

    <h1 style="color:#003366; font-weight:700;">
        Welcome to the Airport System
    </h1>

    <h3 style="color:#005599;">
        <%= (p != null) ? p.getName() : "Guest" %>
    </h3>

    <hr style="border-top:3px solid #003366; width:60%;">

    <p style="font-size:20px; color:#003366;">
        Search flights, manage your itinerary, check in, and receive real-time updates.
    </p>

</div>

</body>
</html>
