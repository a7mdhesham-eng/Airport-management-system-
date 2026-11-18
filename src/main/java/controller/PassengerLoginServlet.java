package controller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import service.PassengerDB;
import model.Passenger;

@WebServlet("/PassengerLoginServlet")
public class PassengerLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ssn = request.getParameter("ssn");

        // DEBUG
        System.out.println("DEBUG: SSN entered = " + ssn);

        // ADMIN LOGIN
        if ("admin".equals(ssn)) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", true);
            response.sendRedirect(request.getContextPath() + "/adminDashboard.jsp");
            return;
        }

        // PASSENGER LOGIN
        PassengerDB pdb = new PassengerDB();
        Passenger passenger = pdb.getPassengerBySSN(ssn);

        // DEBUG
        System.out.println("DEBUG: Passenger = " + passenger);

        if (passenger != null) {

            HttpSession session = request.getSession();
            session.setAttribute("passenger", passenger);

            response.sendRedirect(request.getContextPath() + "/index.jsp");
        }
        else {
            request.setAttribute("error", "Invalid SSN. Try again.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
