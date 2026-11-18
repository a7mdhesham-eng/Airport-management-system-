<nav class="navbar navbar-expand-lg navbar-dark" style="background:#003366; padding:15px;">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/adminDashboard.jsp">
        Admin Panel
    </a>

    <div class="collapse navbar-collapse">
        <ul class="navbar-nav ml-auto">

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/createTerminal.jsp">
                    Create Terminal
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/addPassenger.jsp">
                    Add Passenger
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/addUpdateFlight.jsp">
                    Manage Flights
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link text-danger" href="${pageContext.request.contextPath}/Logout">
                    Logout
                </a>
            </li>

        </ul>
    </div>
</nav>

<style>
body { background:#e6f2ff; }
</style>
