/*
 * package org.tech.controller;
 * 
 * import java.io.IOException; import java.sql.Connection; import
 * java.sql.PreparedStatement;
 * 
 * import dbConnection.DBconnection;
 * 
 * import jakarta.servlet.ServletException; import
 * jakarta.servlet.annotation.WebServlet; import
 * jakarta.servlet.http.HttpServlet; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse;
 * 
 * @WebServlet("/rejectLeaveServ") public class rejectLeaveServ extends
 * HttpServlet {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * protected void doGet(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * try {
 * 
 * // GET ID
 * 
 * String idStr = request.getParameter("id");
 * 
 * if (idStr == null) {
 * 
 * response.getWriter().println("ID Missing");
 * 
 * return; }
 * 
 * int id = Integer.parseInt(idStr);
 * 
 * // DATABASE CONNECTION
 * 
 * Connection con = DBconnection.getConnection();
 * 
 * // UPDATE QUERY
 * 
 * PreparedStatement ps = con.prepareStatement(
 * 
 * "UPDATE leaves SET status='reject' WHERE id=?"
 * 
 * );
 * 
 * ps.setInt(1, id);
 * 
 * int i = ps.executeUpdate();
 * 
 * // REDIRECT
 * 
 * if (i > 0) {
 * 
 * response.sendRedirect("managerecordserv");
 * 
 * } else {
 * 
 * response.getWriter().println("Approve Failed");
 * 
 * }
 * 
 * } catch (Exception e) {
 * 
 * e.printStackTrace();
 * 
 * response.getWriter().println(e);
 * 
 * }
 * 
 * }
 * 
 * 
 * 
 * protected void doPost(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * doGet(request, response); }
 * 
 * }
 */
package org.tech.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dbConnection.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/rejectLeaveServ")
public class rejectLeaveServ extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // GET ID
            String idStr = request.getParameter("id");

            if (idStr == null) {

                response.getWriter().println("ID Missing");

                return;
            }

            int id = Integer.parseInt(idStr);

            // DATABASE CONNECTION
            Connection con = DBconnection.getConnection();

            // UPDATE QUERY
            PreparedStatement ps = con.prepareStatement(

                    "UPDATE leaves SET status='Rejected' WHERE id=?"

            );

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            // REDIRECT
            if (i > 0) {

                response.sendRedirect("managerecordserv");

            } else {

                response.getWriter().println("Reject Failed");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e);

        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}