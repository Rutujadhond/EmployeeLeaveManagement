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

@WebServlet("/deleteLeaveServ")
public class deleteLeaveServ extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // GET ID

            int id = Integer.parseInt(
                    request.getParameter("id"));

            // DATABASE CONNECTION

            Connection con =
                    DBconnection.getConnection();

            // DELETE QUERY

            PreparedStatement ps =
                    con.prepareStatement(

                    "DELETE FROM leaves WHERE id=?"

                    );

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            // REDIRECT

            if(i > 0){

                response.sendRedirect("viewLeaveserv");

            }else{

                response.getWriter().println("Delete Failed");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e);

        }

    }

}