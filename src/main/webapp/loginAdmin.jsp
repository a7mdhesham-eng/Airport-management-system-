<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Login</title>

<link rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

<style>
    body {
        background: #e6f2ff;
        font-family: Arial, sans-serif;
    }

    .login-box {
        width: 400px;
        margin: 160px auto;
        padding: 30px;
        background: white;
        border-radius: 12px;
        border: 2px solid #003366;
        box-shadow: 0 4px 12px rgba(0,0,0,.15);
    }

    h3 {
        text-align: center;
        color: #003366;
        margin-bottom: 20px;
        font-weight: 700;
    }

    .btn-primary {
        background: #003366;
        border: none;
    }
</style>
</head>

<body>

<div class="login-box">
    <h3>Admin Login</h3>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger text-center">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/AdminLoginServlet" method="post">

        <input type="password" name="pin"
               class="form-control mb-3"
               placeholder="Admin PIN" required>

        <input type="password" name="password"
               class="form-control mb-3"
               placeholder="Admin Password" required>

        <button class="btn btn-primary btn-block">Login</button>
    </form>
</div>

</body>
</html>
