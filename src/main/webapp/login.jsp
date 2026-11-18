<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>Passenger Login</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">

<style>
body {
    background:#cfe3ff;
    padding-top:100px;
}
.login-box {
    width:400px;
    margin:auto;
    padding:25px;
    background:white;
    border-radius:12px;
    border:2px solid #003366;
}
</style>
</head>

<body>

<div class="login-box">
<h3 class="text-center" style="color:#003366;">Passenger Login</h3>

<form action="${pageContext.request.contextPath}/PassengerLoginServlet" method="post">
    <input name="ssn" placeholder="Enter SSN" class="form-control mb-3" required>
    <button class="btn btn-primary btn-block">Login</button>
</form>

</div>

</body>
</html>
