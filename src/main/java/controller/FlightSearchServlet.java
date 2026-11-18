package controller;

import service.FlightDB;
import model.Flight;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.util.List;
import java.io.IOException;

@WebServlet("/FlightSearch")
public class FlightSearchServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String src = req.getParameter("source");
        String dest = req.getParameter("destination");

        List<Flight> flights = new FlightDB().searchFlights(src, dest);

        req.setAttribute("flights", flights);
        req.getRequestDispatcher("searchFlights.jsp").forward(req, res);
    }
}
