package controller;

import service.TerminalDB;
import model.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/CreateTerminal")
public class CreateTerminalServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("terminalId"));
        String name = req.getParameter("name");
        String type = req.getParameter("type").trim().toLowerCase();

        AbstractTerminalFactory factory = null;

        switch (type) {
            case "domestic":
                factory = DomesticTerminalFactory.getInstance();
                break;
            case "international":
                factory = InternationalTerminalFactory.getInstance();
                break;
            case "cargo":
                factory = CargoTerminalFactory.getInstance();
                break;
            default:
                req.setAttribute("error", "Invalid terminal type: " + type);
                req.getRequestDispatcher("createTerminal.jsp").forward(req, res);
                return;
        }

        // STEP 1 — CREATE TERMINAL OBJECT
        Terminal t = factory.createTerminal(name, id);

        // STEP 2 — SAVE IN DATABASE
        TerminalDB tdb = new TerminalDB();
        tdb.insertTerminal(t);

        

        res.sendRedirect("adminDashboard.jsp");
    }
}
