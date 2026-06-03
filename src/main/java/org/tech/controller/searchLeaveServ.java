package org.tech.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search")
public class searchLeaveServ extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String keyword =
                    request.getParameter("keyword");

            Connection con =
                    DBconnection.getConnection();

            PreparedStatement ps;

            // IF SEARCH BOX EMPTY

            if(keyword == null || keyword.trim().isEmpty()){

                ps = con.prepareStatement(

                "SELECT leaves.*, users.name " +
                "FROM leaves " +
                "JOIN users ON leaves.user_id = users.id"

                );

            }else{

                // SEARCH QUERY

                ps = con.prepareStatement(

                "SELECT leaves.*, users.name " +
                "FROM leaves " +
                "JOIN users ON leaves.user_id = users.id " +
                "WHERE users.name LIKE ? " +
                "OR leaves.leave_type LIKE ? " +
                "OR leaves.status LIKE ?"

                );

                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");
                ps.setString(3, "%" + keyword + "%");

            }

            ResultSet rs = ps.executeQuery();

            // HTML START

            out.println("<html>");

            out.println("<head>");

            out.println("<title>Search Leave</title>");

            out.println("<style>");

            out.println("body{");
            out.println("font-family:Arial;");
            out.println("background:#f4f6fb;");
            out.println("padding:30px;");
            out.println("}");

            out.println("h1{");
            out.println("margin-bottom:20px;");
            out.println("}");

            // SEARCH BOX

            out.println(".search-box{");
            out.println("margin-bottom:30px;");
            out.println("}");

            out.println("input{");
            out.println("padding:12px;");
            out.println("width:300px;");
            out.println("border:1px solid #ccc;");
            out.println("border-radius:5px;");
            out.println("}");

            out.println("button{");
            out.println("padding:12px 20px;");
            out.println("background:black;");
            out.println("color:white;");
            out.println("border:none;");
            out.println("border-radius:5px;");
            out.println("cursor:pointer;");
            out.println("}");

            // TABLE

            out.println("table{");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("background:white;");
            out.println("}");

            out.println("th{");
            out.println("background:black;");
            out.println("color:white;");
            out.println("padding:15px;");
            out.println("}");

            out.println("td{");
            out.println("padding:14px;");
            out.println("border-bottom:1px solid #ddd;");
            out.println("text-align:center;");
            out.println("}");

            out.println("tr:hover{");
            out.println("background:#f1f1f1;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // TITLE

            out.println("<h1>Search Employee Leave Records</h1>");

            // SEARCH FORM

            out.println("<div class='search-box'>");

            out.println("<form action='search' method='get'>");

            out.println("<input type='text' name='keyword' placeholder='Search Employee / Leave Type / Status'>");

            out.println("<button type='submit'>Search</button>");

            out.println("</form>");

            out.println("</div>");

            // TABLE START

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Employee</th>");
            out.println("<th>Leave Type</th>");
            out.println("<th>From Date</th>");
            out.println("<th>To Date</th>");
            out.println("<th>Reason</th>");
            out.println("<th>Status</th>");

            out.println("</tr>");

            // LOOP

            while(rs.next()){

                out.println("<tr>");

                out.println("<td>");
                out.println(rs.getString("name"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("leave_type"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("from_date"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("to_date"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("reason"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("status"));
                out.println("</td>");

                out.println("</tr>");

            }

            // END TABLE

            out.println("</table>");

            out.println("</body>");

            out.println("</html>");

        } catch(Exception e){

            e.printStackTrace();

            response.getWriter().println(e);

        }

    }

}