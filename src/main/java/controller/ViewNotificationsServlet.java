package controller;

import model.Passenger;
import service.ChangesDB;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ViewNotifications")
public class ViewNotificationsServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = (Passenger) req.getSession().getAttribute("passenger");

        ChangesDB cdb = new ChangesDB();
        List<String> messages = cdb.getChangesForPassenger(p.getPassengerId());

        req.setAttribute("messages", messages);
        req.getRequestDispatcher("notifications.jsp").forward(req, res);
    }
}
