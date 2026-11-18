<nav class="navbar navbar-expand-lg navbar-dark" style="background:#003366; padding:15px;">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/index.jsp">
         Airport System
    </a>

    <div class="collapse navbar-collapse">
        <ul class="navbar-nav ml-auto">

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/searchFlights.jsp">Search Flights</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/itinerary.jsp">My Itinerary</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/boarding.jsp">Boarding Passes</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/ViewNotifications">Notifications</a>
            </li>

            <li class="nav-item">
                <a class="nav-link text-danger" href="${pageContext.request.contextPath}/Logout">Logout</a>
            </li>

        </ul>
    </div>
</nav>

<style>
body { background:#e6f2ff; }
</style>
