<%@ include file="adminNav.jsp" %>

<!DOCTYPE html>
<html>
<head>
<title>Create Terminal</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>

<body>

<div class="container text-center" style="margin-top:80px;">

    <h1 style="color:#003366; font-weight:700;">
        Create New Terminal
    </h1>

    <h4 style="color:#005599; font-weight:600;">
        Add a Domestic, International, or Cargo Terminal
    </h4>

    <hr style="border-top:3px solid #003366; width:60%;">

    <div class="mx-auto" style="max-width:450px; text-align:left;">

        <form action="${pageContext.request.contextPath}/CreateTerminal" method="post">

            <label style="color:#003366; font-weight:600;">Terminal ID:</label>
            <input name="terminalId" class="form-control mb-3" placeholder="Enter Terminal ID" required>

            <label style="color:#003366; font-weight:600;">Terminal Name:</label>
            <input name="name" class="form-control mb-3" placeholder="Enter Terminal Name" required>

            <label style="color:#003366; font-weight:600;">Terminal Type:</label>
            <select name="type" class="form-control mb-4">
                <option value="domestic">Domestic</option>
                <option value="international">International</option>
                <option value="cargo">Cargo</option>
            </select>

            <button class="btn btn-primary btn-block" 
                    style="background:#003366; border:none;">
                Create Terminal
            </button>

        </form>

    </div>

</div>

</body>
</html>
