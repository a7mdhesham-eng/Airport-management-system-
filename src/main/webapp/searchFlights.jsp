<%@ page import="java.util.*, model.Flight" %>
<%@ include file="passengerNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<title>Search Flights</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

<style>
.card-flight {
    width:300px;
    background:white;
    border:2px solid #003366;
    border-radius:12px;
    padding:15px;
    margin:15px;
}
</style>
</head>

<body>

<h2 class="text-center" style="color:#003366;">Search Flights</h2>

<div class="container">
<form action="${pageContext.request.contextPath}/FlightSearch" method="post" 
      class="mx-auto" style="width:400px;">
    
    <input name="source" placeholder="Source" class="form-control mb-2" required>
    <input name="destination" placeholder="Destination" class="form-control mb-2" required>
    <button class="btn btn-primary btn-block">Search</button>
</form>
</div>

<hr>

<%
List<Flight> flights = (List<Flight>) request.getAttribute("flights");
if (flights != null && !flights.isEmpty()) {
%>

<div class="container row justify-content-center">

<% for (Flight f : flights) { %>

<div class="card-flight">

    <h5 style="color:#003366;"><%= f.getSource() %> <%= f.getDestination() %></h5>
    <p>Departure: <%= f.getDepartureTime() %></p>
    <p>Status: <%= f.getStatus() %></p>
    <p>Terminal: <%= f.getTerminalId() %></p>

    <form action="${pageContext.request.contextPath}/AddToItinerary" method="post">
        <input type="hidden" name="flightId" value="<%= f.getFlightId() %>">
        <button class="btn btn-primary btn-block">Add to Itinerary</button>
    </form>

</div>

<% } %>

</div>

<% } %>

</body>
</html>
