package controller;

import service.FlightDB;
import model.Itinerary;
import model.Flight;
import model.Passenger;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/AddToItinerary")
public class AddToItineraryServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = (Passenger) req.getSession().getAttribute("passenger");
        int flightId = Integer.parseInt(req.getParameter("flightId"));

        Flight f = new FlightDB().getFlightById(flightId);

        p.getItinerary().addFlight(f);

        res.sendRedirect("itinerary.jsp");
    }
}
