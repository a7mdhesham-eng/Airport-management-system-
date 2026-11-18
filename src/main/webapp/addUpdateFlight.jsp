<%@ page import="java.util.List" %>
<%@ page import="model.Flight" %>
<%@ page import="service.FlightDB" %>
<%@ include file="adminNav.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Manage Flights</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css" />

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #e8f1ff;
        }

        h2 {
            color: #003366;
            text-align: center;
            margin-top: 120px;
            margin-bottom: 30px;
            font-weight: 700;
        }

        h3 {
            color: #005599;
            font-weight: 600;
        }

        .container { margin-top: 40px; }

        /* FORM CARD */
        form {
            background-color: #ffffff;
            border-radius: 12px;
            padding: 20px;
            box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
        }

        input, select {
            border-radius: 8px;
            padding: 10px;
            border: 2px solid #b3cce6;
        }

        button[type="submit"] {
            background-color: #003366;
            color: white;
            border-radius: 8px;
            padding: 10px 15px;
            border: none;
        }

        button[type="submit"]:hover {
            background-color: #002244;
        }

        /* TABLE STYLE */
        table {
            background-color: #ffffff;
            border-radius: 8px;
            width: 100%;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        th {
            background-color: #003366;
            color: white;
            border: 2px solid #003366;
        }

        td {
            border: 1px solid #cdd9ea;
        }

        .btn-warning {
            background-color: #ccddf8;
            color: #003366;
            border-radius: 5px;
        }

        .btn-warning:hover {
            background-color: #003366;
            color: white;
        }

        .btn-delete {
            background-color: #dc3545;
            color: white;
            border: none;
            padding: 5px 10px;
            border-radius: 5px;
        }

        .btn-delete:hover {
            background-color: #b52a36;
        }
    </style>
</head>

<body>

<!---------------------- TITLE ------------------------>
<h2>Manage Flights</h2>

<div class="container">
    <div class="row">

        <!--------------------------------- LEFT SIDE: ADD FLIGHT FORM --------------------------------->
        <div class="col-md-12">
            <h3>Add New Flight</h3>

            <% if (request.getAttribute("error") != null) { %>
                <div style="color:red; text-align:center;">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>

            <form action="${pageContext.request.contextPath}/AddFlight" method="post">

                <input type="text" name="source" placeholder="Source" required class="form-control mb-2">
                <input type="text" name="destination" placeholder="Destination" required class="form-control mb-2">
               <input type="datetime-local" name="departure"  class="form-control mb-2" required>
                <select name="terminalType" class="form-control mb-2" required>
                  <option value="domestic">Domestic Terminal</option>
                  <option value="international">International Terminal</option>
                  <option value="cargo">Cargo Terminal</option>
                </select>

                <button type="submit" class="btn btn-primary">Add Flight</button>
            </form>
        </div>

        <!--------------------------------- RIGHT SIDE: FLIGHT LIST TABLE -------------------------------->
        <div class="col-md-12 mt-4">
            <h3>Existing Flights</h3>

            <table class="table table-bordered mt-3">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Source</th>
                        <th>Destination</th>
                        <th>Departure</th>
                        <th>Terminal</th>
                        <th>Status</th>
                        <th>Edit</th>
                  
                    </tr>
                </thead>

                <tbody>
                    <%
                        FlightDB fdb = new FlightDB();
                        List<Flight> flights = fdb.getAllFlights();
                        for (Flight fl : flights) {
                    %>
                    <tr>
                        <td><%= fl.getFlightId() %></td>
                        <td><%= fl.getSource() %></td>
                        <td><%= fl.getDestination() %></td>
                        <td><%= fl.getDepartureTime() %></td>
                        <td><%= fl.getTerminalId() %></td>
                        <td><%= fl.getStatus() %></td>

                        <td>
                            <a href="EditFlight?flightId=<%= fl.getFlightId() %>" class="btn btn-warning btn-sm">Edit</a>

                        </td>

                        
                    </tr>
                    <% } %>
                </tbody>
            </table>

        </div>

    </div>
</div>

</body>
</html>
