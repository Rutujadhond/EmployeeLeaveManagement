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
 * @WebServlet("/approveLeaveServ") public class approveLeaveServ extends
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
 * int id = Integer.parseInt(request.getParameter("id"));
 * 
 * // DATABASE CONNECTION
 * 
 * Connection con = DBconnection.getConnection();
 * 
 * // DELETE QUERY
 * 
 * PreparedStatement ps = con.prepareStatement(
 * 
 * "UPDATE leaves SET status='Approve' WHERE id=?"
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
 * response.sendRedirect("approveLeaveServ");
 * 
 * } else {
 * 
 * response.getWriter().println("apporved Failed");
 * 
 * }
 * 
 * } catch (Exception e) {
 * 
 * e.printStackTrace();
 * 
 * response.getWriter().println("error is" + e);
 * 
 * }
 * 
 * }
 * 
 * }
 * 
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
 * @WebServlet("/approveLeaveServ") public class approveLeaveServ extends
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
 * "UPDATE leaves SET status='Approved' WHERE id=?"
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

@WebServlet("/approveLeaveServ")
public class approveLeaveServ extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // GET ID FROM URL
            String idStr = request.getParameter("id");

            // CHECK IF ID EXISTS
            if (idStr == null || idStr.isEmpty()) {

                response.getWriter().println("ID Missing");

                return;
            }

            // CONVERT STRING TO INTEGER
            int id = Integer.parseInt(idStr);

            // DATABASE CONNECTION
            Connection con = DBconnection.getConnection();

            // UPDATE STATUS
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE leaves SET status=? WHERE id=?"
            );

            ps.setString(1, "Approved");

            ps.setInt(2, id);

            // EXECUTE QUERY
            int i = ps.executeUpdate();

            // CHECK SUCCESS
            if (i > 0) {

                response.sendRedirect("managerecordserv");

            } else {

                response.getWriter().println("Approve Failed");
            }

            // CLOSE CONNECTIONS
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println("Error : " + e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}