package controller;

import model.*;
import service.AirportFacade;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/CheckoutItinerary")
public class CheckoutItineraryServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = (Passenger) req.getSession().getAttribute("passenger");
        String type = req.getParameter("ticketType");

        CheckInStrategy strategy = null;

        switch (type) {
            case "economy":  strategy = new EconomyPrice(); break;
            case "business": strategy = new BusinessPrice(); break;
            case "student":  strategy = new StudentPrice(); break;
        }

        AirportFacade facade = new AirportFacade(strategy);
        facade.checkIn(p, p.getItinerary());

        p.getItinerary().getFlights().clear();

        res.sendRedirect("boarding.jsp");
    }
}
