package controller;

import service.FlightDB;
import model.Flight;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/EditFlight")
public class EditFlightServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String idStr = req.getParameter("flightId");

        if (idStr == null) {
            res.sendRedirect("addUpdateFlight.jsp");
            return;
        }

        int flightId = Integer.parseInt(idStr);

        FlightDB fdb = new FlightDB();
        Flight f = fdb.getFlightById(flightId);

        if (f == null) {
            req.setAttribute("error", "Flight not found.");
            req.getRequestDispatcher("addUpdateFlight.jsp").forward(req, res);
            return;
        }

        req.setAttribute("flight", f);
        req.getRequestDispatcher("editFlight.jsp").forward(req, res);
    }
}
