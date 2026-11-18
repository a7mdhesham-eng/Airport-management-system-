package controller;

import service.FlightDB;
import service.TerminalDB;
import model.Flight;
import model.Terminal;


import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/AddFlight")
public class AddFlightServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String source = request.getParameter("source");
        String destination = request.getParameter("destination");

        // Raw HTML datetime-local → "2025-02-10T13:00"
        String departureRaw = request.getParameter("departure");
        String departure = departureRaw.replace("T", " ") + ":00";

        String type = request.getParameter("terminalType").trim().toLowerCase();

        // STEP 1 — GET TERMINAL FROM DB
        TerminalDB tdb = new TerminalDB();
        Terminal terminal = tdb.getTerminalByType(type);

        if (terminal == null) {
            request.setAttribute("error", "Invalid terminal type selected.");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }

        

        // STEP 3 — CREATE FLIGHT
        Flight f = new Flight();
        f.setSource(source);
        f.setDestination(destination);
        f.setDepartureTime(departure);
        f.setStatus("Scheduled");
        f.setTerminalId(terminal.getTerminalId());

        // STEP 4 — SAVE FLIGHT INTO DB
        FlightDB fdb = new FlightDB();
        if (fdb.addFlight(f)) {
            response.sendRedirect("addUpdateFlight.jsp");
        } else {
            request.setAttribute("error", "Failed to add flight.");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
        }
    }
}
