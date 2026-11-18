<%@ page language="java" %>
<%@ page import="java.util.*" %>
<%@ include file="passengerNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flight Notifications</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

    <style>
        body {
            background: #e6f2ff;
        }

        .notification-card {
            background: white;
            border-left: 6px solid #003366;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 6px;
            box-shadow: 0px 3px 8px rgba(0,0,0,0.1);
        }

        h2 {
            color: #003366;
            font-weight: 700;
            margin-bottom: 30px;
        }

        .empty-msg {
            color: #777;
            font-size: 18px;
            margin-top: 40px;
        }
    </style>
</head>

<body>

<div class="container mt-5">

    <h2 class="text-center">Flight Notifications</h2>

    <%
        List<String> messages =
            (List<String>) request.getAttribute("messages");

        if (messages == null || messages.isEmpty()) {
    %>

        <p class="text-center empty-msg">
            No notifications available.
        </p>

    <%
        } else {
            for (String msg : messages) {
    %>

        <div class="notification-card">
            <p><%= msg %></p>
        </div>

    <%
            }
        }
    %>

</div>

</body>
</html>
