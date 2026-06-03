/*
 * package org.tech.controller;
 * 
 * import jakarta.servlet.ServletException; import java.sql.*;
 * 
 * import dbConnection.DBconnection; import
 * jakarta.servlet.annotation.WebServlet; import
 * jakarta.servlet.http.HttpServlet; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse;
 * 
 * import java.io.IOException; import java.io.PrintWriter;
 * 
 * @WebServlet("/managerecordserv") public class managerecordserv extends
 * HttpServlet {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * protected void doGet(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * response.setContentType("text/html");
 * 
 * PrintWriter out = response.getWriter();
 * 
 * try {
 * 
 * Connection conn = DBconnection.getConnection();
 * 
 * PreparedStatement stmt = conn.prepareStatement(
 * "SELECT leaves.*, users.name FROM leaves JOIN users ON leaves.user_id = users.id"
 * );
 * 
 * ResultSet rs = stmt.executeQuery();
 * 
 * out.println("<html>");
 * 
 * out.println("<head>");
 * 
 * out.println("<title>Manage Leaves</title>");
 * 
 * out.println("<style>");
 * 
 * out.println("body{"); out.println("font-family:Arial;");
 * out.println("background:#f4f5f7;"); out.println("padding:30px;");
 * out.println("}");
 * 
 * out.println("h1{"); out.println("margin-bottom:20px;"); out.println("}");
 * 
 * out.println("table{"); out.println("width:100%;");
 * out.println("border-collapse:collapse;"); out.println("background:white;");
 * out.println("}");
 * 
 * out.println("th{"); out.println("background:black;");
 * out.println("color:white;"); out.println("padding:15px;"); out.println("}");
 * 
 * out.println("td{"); out.println("padding:14px;");
 * out.println("border-bottom:1px solid #ddd;");
 * out.println("text-align:center;"); out.println("}");
 * 
 * out.println(".btn{"); out.println("padding:8px 14px;");
 * out.println("color:white;"); out.println("text-decoration:none;");
 * out.println("border-radius:5px;"); out.println("margin-right:5px;");
 * out.println("border:none;"); out.println("cursor:pointer;");
 * out.println("}");
 * 
 * out.println(".approve{"); out.println("background:green;"); out.println("}");
 * 
 * out.println(".reject{"); out.println("background:orange;"); out.println("}");
 * 
 * out.println(".delete{"); out.println("background:red;"); out.println("}");
 * 
 * out.println(".success{"); out.println("background:green;");
 * out.println("cursor:not-allowed;"); out.println("}");
 * 
 * out.println(".rejected{"); out.println("background:gray;");
 * out.println("cursor:not-allowed;"); out.println("}");
 * 
 * out.println("</style>");
 * 
 * out.println("</head>");
 * 
 * out.println("<body>");
 * 
 * out.println("<h1>Manage Employee Leaves</h1>");
 * 
 * out.println("<table>");
 * 
 * out.println("<tr>");
 * 
 * out.println("<th>Employee</th>"); out.println("<th>Leave Type</th>");
 * out.println("<th>From</th>"); out.println("<th>To</th>");
 * out.println("<th>Reason</th>"); out.println("<th>Status</th>");
 * out.println("<th>Actions</th>");
 * 
 * out.println("</tr>");
 * 
 * while (rs.next()) {
 * 
 * String status = rs.getString("status");
 * 
 * out.println("<tr>");
 * 
 * out.println("<td>"); out.println(rs.getString("name")); out.println("</td>");
 * 
 * out.println("<td>"); out.println(rs.getString("leave_type"));
 * out.println("</td>");
 * 
 * out.println("<td>"); out.println(rs.getString("from_date"));
 * out.println("</td>");
 * 
 * out.println("<td>"); out.println(rs.getString("to_date"));
 * out.println("</td>");
 * 
 * out.println("<td>"); out.println(rs.getString("reason"));
 * out.println("</td>");
 * 
 * out.println("<td>"); out.println(status); out.println("</td>");
 * 
 * out.println("<td>");
 * 
 * // SHOW BUTTONS ONLY IF STATUS IS PENDING if
 * (status.equalsIgnoreCase("Pending")) {
 * 
 * out.println("<a class='btn approve' href='approveLeaveServ?id=" +
 * rs.getInt("id") + "'>Approve</a>");
 * 
 * out.println("<a class='btn reject' href='rejectLeaveServ?id=" +
 * rs.getInt("id") + "'>Reject</a>"); }
 * 
 * // SHOW APPROVED BUTTON else if (status.equalsIgnoreCase("Approved")) {
 * 
 * out.println("<button class='btn success' disabled>" + "Approve" +
 * "</button>"); }
 * 
 * // SHOW REJECTED BUTTON else if (status.equalsIgnoreCase("Rejected")) {
 * 
 * out.println("<button class='btn rejected' disabled>" + "Rejected" +
 * "</button>"); }
 * 
 * // DELETE BUTTON ALWAYS VISIBLE
 * out.println("<a class='btn delete' href='delete?id=" + rs.getInt("id") +
 * "'>Delete</a>");
 * 
 * out.println("</td>");
 * 
 * out.println("</tr>"); }
 * 
 * out.println("</table>");
 * 
 * out.println("</body>");
 * 
 * out.println("</html>");
 * 
 * }
 * 
 * catch (Exception e) {
 * 
 * out.println(e); } }
 * 
 * protected void doPost(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * doGet(request, response); } }
 */
package org.tech.controller;

import jakarta.servlet.ServletException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/managerecordserv")
public class managerecordserv extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {

            // DATABASE CONNECTION
            conn = DBconnection.getConnection();

            // SQL QUERY
            stmt = conn.prepareStatement(
                    "SELECT leaves.*, users.name FROM leaves " +
                    "JOIN users ON leaves.user_id = users.id"
            );

            rs = stmt.executeQuery();

            // HTML START
            out.println("<html>");

            out.println("<head>");

            out.println("<title>Manage Leaves</title>");

            // CSS
            out.println("<style>");

            out.println("body{");
            out.println("font-family:Arial;");
            out.println("background:#f4f5f7;");
            out.println("padding:30px;");
            out.println("}");

            out.println("h1{");
            out.println("margin-bottom:20px;");
            out.println("}");

            out.println("table{");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("background:white;");
            out.println("box-shadow:0 0 10px rgba(0,0,0,0.1);");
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

            out.println(".btn{");
            out.println("padding:8px 14px;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:5px;");
            out.println("margin-right:5px;");
            out.println("border:none;");
            out.println("cursor:pointer;");
            out.println("display:inline-block;");
            out.println("}");

            out.println(".approve{");
            out.println("background:green;");
            out.println("}");

            out.println(".reject{");
            out.println("background:orange;");
            out.println("}");

            out.println(".delete{");
            out.println("background:red;");
            out.println("}");

            out.println(".success{");
            out.println("background:green;");
            out.println("cursor:not-allowed;");
            out.println("opacity:0.8;");
            out.println("}");

            out.println(".rejected{");
            out.println("background:gray;");
            out.println("cursor:not-allowed;");
            out.println("opacity:0.8;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            out.println("<h1>Manage Employee Leaves</h1>");

            // TABLE START
            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Employee</th>");
            out.println("<th>Leave Type</th>");
            out.println("<th>From Date</th>");
            out.println("<th>To Date</th>");
            out.println("<th>Reason</th>");
            out.println("<th>Status</th>");
            out.println("<th>Actions</th>");
            out.println("</tr>");

            // FETCH RECORDS
            while (rs.next()) {

                String status = rs.getString("status");

                out.println("<tr>");

                out.println("<td>" + rs.getString("name") + "</td>");

                out.println("<td>" + rs.getString("leave_type") + "</td>");

                out.println("<td>" + rs.getString("from_date") + "</td>");

                out.println("<td>" + rs.getString("to_date") + "</td>");

                out.println("<td>" + rs.getString("reason") + "</td>");

                out.println("<td>" + status + "</td>");

                out.println("<td>");

                // IF STATUS IS PENDING
                if (status.equalsIgnoreCase("Pending")) {

                    out.println(
                            "<a class='btn approve' href='approveLeaveServ?id="
                                    + rs.getInt("id")
                                    + "'>Approve</a>"
                    );

                    out.println(
                            "<a class='btn reject' href='rejectLeaveServ?id="
                                    + rs.getInt("id")
                                    + "'>Reject</a>"
                    );
                }

                // IF STATUS IS APPROVED
                else if (status.equalsIgnoreCase("Approve")) {

                    out.println(
                            "<button class='btn success' disabled>Approve</button>"
                    );
                }

                // IF STATUS IS REJECTED
                else if (status.equalsIgnoreCase("Rejecte")) {

                    out.println(
                            "<button class='btn rejected' disabled>Rejecte</button>"
                    );
                }

                // DELETE BUTTON ALWAYS VISIBLE
                out.println(
                        "<a class='btn delete' href='delete?id="
                                + rs.getInt("id")
                                + "'>Delete</a>"
                );

                out.println("</td>");

                out.println("</tr>");
            }

            // TABLE END
            out.println("</table>");

            out.println("</body>");

            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Error : " + e + "</h2>");
        }

        finally {

            try {

                if (rs != null)
                    rs.close();

                if (stmt != null)
                    stmt.close();

                if (conn != null)
                    conn.close();

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}