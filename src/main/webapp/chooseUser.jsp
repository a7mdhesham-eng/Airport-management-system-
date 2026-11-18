<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Choose User</title>

<link rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

<style>
    body {
        font-family: Arial, sans-serif;
        background: #e6f2ff;
    }

    h2 {
        color: #003366;
        text-align: center;
        margin-top: 180px;
        margin-bottom: 30px;
        font-weight: 700;
    }

    .main-container {
        display: flex;
        justify-content: center;
        gap: 40px;
    }

    .choose-box {
        width: 300px;
        height: 220px;
        padding: 40px;
        text-align: center;
        border-radius: 12px;
        background: white;
        border: 2px solid #003366;
        box-shadow: 4px 4px 12px rgba(0,0,0,.15);
        transition: transform 0.3s;
    }

    .choose-box:hover {
        transform: translateY(-10px);
    }

    .choose-box a {
        text-decoration: none;
        color: #003366;
    }

    .choose-box h3 {
        font-weight: 700;
    }
</style>
</head>

<body>

<h2>Select User Type</h2>

<div class="main-container">

    <div class="choose-box">
        <a href="${pageContext.request.contextPath}/loginAdmin.jsp">
            <h3>Admin</h3>
            <p>Manage terminals, flights, passengers</p>
        </a>
    </div>

    <div class="choose-box">
        <a href="${pageContext.request.contextPath}/login.jsp">
            <h3>Passenger</h3>
            <p>Search flights, check-in, notifications</p>
        </a>
    </div>

</div>

</body>
</html>
