package controller;

import model.Flight;
import service.FlightDB;
import service.ChangesDB;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/UpdateFlight")
public class UpdateFlightServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int flightId = Integer.parseInt(req.getParameter("flightId"));
        String newStatus = req.getParameter("status");

        FlightDB fdb = new FlightDB();
        Flight f = fdb.getFlightById(flightId);

        if (f == null) {
            req.setAttribute("error", "Flight not found");
            req.getRequestDispatcher("addUpdateFlight.jsp").forward(req, res);
            return;
        }

        // 1️⃣ UPDATE FLIGHT STATUS
        fdb.updateFlightStatus(flightId, newStatus);

        // 2️⃣ INSERT CHANGE (OBSERVER EFFECT)
        String msg = "Flight from " + f.getSource() +
                     " to " + f.getDestination() +
                     " is now " + newStatus;

        ChangesDB cdb = new ChangesDB();
        cdb.insertChange(flightId, msg);

        res.sendRedirect("addUpdateFlight.jsp");
    }
}
