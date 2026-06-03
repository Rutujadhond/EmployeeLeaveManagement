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

@WebServlet("/updateLeaveServ")
public class updateLeaveServ extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // GET FORM DATA

            int id = Integer.parseInt(
                    request.getParameter("id"));

            String leaveType =
                    request.getParameter("leaveType");

            String fromDate =
                    request.getParameter("fromDate");

            String toDate =
                    request.getParameter("toDate");

            String reason =
                    request.getParameter("reason");

            // DATABASE CONNECTION

            Connection con =
                    DBconnection.getConnection();

            // UPDATE QUERY

            PreparedStatement ps =
                    con.prepareStatement(

                    "UPDATE leaves SET leave_type=?, from_date=?, to_date=?, reason=? WHERE id=?"

                    );

            ps.setString(1, leaveType);

            ps.setString(2, fromDate);

            ps.setString(3, toDate);

            ps.setString(4, reason);

            ps.setInt(5, id);

            int i = ps.executeUpdate();

            // REDIRECT

            if(i > 0){

                response.sendRedirect("viewLeaveserv");

            }else{

                response.getWriter().println("Update Failed");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e);

        }

    }

}