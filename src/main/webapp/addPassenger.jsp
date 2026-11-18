<%@ include file="adminNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<title>Add Passenger</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>

<body>

<div class="container text-center" style="margin-top:80px;">

    <h1 style="color:#003366; font-weight:700;">Add New Passenger</h1>
    <h4 style="color:#005599; font-weight:600;">Register a passenger in the airport system</h4>

    <hr style="border-top:3px solid #003366; width:60%;">

    <div class="mx-auto" style="max-width:450px; text-align:left;">

        <form action="${pageContext.request.contextPath}/AddPassenger" method="post">

            <label style="color:#003366; font-weight:600;">Passenger Name:</label>
            <input name="name" class="form-control mb-3" placeholder="Enter passenger name" required>

            <label style="color:#003366; font-weight:600;">Social Security Number:</label>
            <input name="ssn" class="form-control mb-4" placeholder="Enter SSN" required>

            <button class="btn btn-primary btn-block"
                    style="background:#003366; border:none;">
                Add Passenger
            </button>

        </form>

    </div>

</div>

</body>
</html>
