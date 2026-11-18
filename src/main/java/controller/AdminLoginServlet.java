package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String pin = req.getParameter("pin");
        String password = req.getParameter("password");

        // HARD-CODED ADMIN CREDENTIALS
        if ("123456".equals(pin) && "1234".equals(password)) {

            HttpSession session = req.getSession();
            session.setAttribute("admin", true);

            res.sendRedirect(req.getContextPath() + "/adminDashboard.jsp");
        }
        else {
            req.setAttribute("error", "Invalid PIN or Password");
            req.getRequestDispatcher("loginAdmin.jsp").forward(req, res);
        }
    }
}
