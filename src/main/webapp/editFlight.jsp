<%@ page import="model.Flight" %>
<%@ include file="adminNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<title>Edit Flight</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>

<body>

<%
Flight f = (Flight) request.getAttribute("flight");
%>

<div class="container text-center" style="margin-top:80px;">

    <h1 style="color:#003366; font-weight:700;">Edit Flight</h1>
    

    <hr style="border-top:3px solid #003366; width:60%;">

    <div class="mx-auto" style="max-width:450px; text-align:left;">

        <form action="${pageContext.request.contextPath}/UpdateFlight" method="post">

            <input type="hidden" name="flightId" value="<%= f.getFlightId() %>">

            <label style="color:#003366; font-weight:600;">Status:</label>
            <select name="status" class="form-control mb-4">
                <option>Scheduled</option>
                <option>Boarding</option>
                <option>Delayed</option>
                <option>Departed</option>
            </select>

            <button class="btn btn-primary btn-block"
                    style="background:#003366; border:none;">
                Update Flight
            </button>

        </form>

    </div>

</div>

</body>
</html>
