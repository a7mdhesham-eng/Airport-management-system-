<%@ page import="java.util.*, model.*" %>
<%@ include file="passengerNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<title>Boarding Passes</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

<style>
.pass-card {
    background:white;
    border-left:5px solid #003366;
    padding:15px;
    margin-bottom:15px;
}
</style>
</head>

<body>

<%
Passenger p = (Passenger) session.getAttribute("passenger");
List<BoardingPass> passes = new service.BoardingPassDB().getByPassenger(p.getPassengerId());
%>

<div class="container mt-4">

<h2 class="text-center" style="color:#003366;">Your Boarding Passes</h2>

<% for (BoardingPass bp : passes) { %>

<div class="pass-card">
    <h4>Flight ID: <%= bp.getFlightId() %></h4>
    <p>Terminal: <%= bp.getTerminalId() %></p>
    <p>Total Price: $<%= bp.getTotalPrice() %></p>
</div>

<% } %>

</div>

</body>
</html>
