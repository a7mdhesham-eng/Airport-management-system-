package controller;

import service.PassengerDB;
import model.Passenger;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/AddPassenger")
public class AddPassengerServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = new Passenger();
        p.setName(req.getParameter("name"));
        p.setSsn(req.getParameter("ssn"));

        PassengerDB pdb = new PassengerDB();
        pdb.addPassenger(p);

        res.sendRedirect("adminDashboard.jsp");
    }
}
