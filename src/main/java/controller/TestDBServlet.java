package controller;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import connection.DB;

@WebServlet("/TestDB")
public class TestDBServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Connection c = DB.getConnection();

        if (c != null) {
            resp.getWriter().println("DB CONNECTION OK: " + c.toString());
        } else {
            resp.getWriter().println("DB CONNECTION FAILED");
        }
    }
}
