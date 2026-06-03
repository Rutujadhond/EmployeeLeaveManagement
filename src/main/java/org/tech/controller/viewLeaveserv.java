/*
 * package org.tech.controller;
 * 
 * import java.io.IOException; import java.io.PrintWriter; import
 * java.sql.Connection; import java.sql.PreparedStatement; import
 * java.sql.ResultSet;
 * 
 * import dbConnection.DBconnection; import jakarta.servlet.ServletException;
 * import jakarta.servlet.annotation.WebServlet; import
 * jakarta.servlet.http.HttpServlet; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse; import
 * jakarta.servlet.http.HttpSession;
 * 
 * @WebServlet("/viewLeaveserv") public class viewLeaveserv extends HttpServlet
 * {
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
 * SESSION
 * 
 * HttpSession session = request.getSession(false);
 * 
 * if (session == null) {
 * 
 * out.println("Session Expired"); return; }
 * 
 * Object obj = session.getAttribute("userId");
 * 
 * if (obj == null) {
 * 
 * out.println("User Not Logged In"); return; }
 * 
 * int userId = (Integer) obj;
 * 
 * try {
 * 
 * Connection con = DBconnection.getConnection();
 * 
 * PreparedStatement ps = con.prepareStatement(
 * "select * from leaves where user_id=?");
 * 
 * ps.setInt(1, userId);
 * 
 * ResultSet rs = ps.executeQuery();
 * 
 * out.println("<html>");
 * 
 * out.println("<head>");
 * 
 * out.println("<title>View Leaves</title>");
 * 
 * out.println("<style>");
 * 
 * out.println("body{"); out.println("font-family:Arial;");
 * out.println("background:#f4f5f7;"); out.println("padding:30px;");
 * out.println("}");
 * 
 * out.println("table{"); out.println("width:100%;");
 * out.println("border-collapse:collapse;"); out.println("background:white;");
 * out.println("}");
 * 
 * out.println("th{"); out.println("background:#16233b;");
 * out.println("color:white;"); out.println("padding:15px;"); out.println("}");
 * 
 * out.println("td{"); out.println("padding:14px;");
 * out.println("border-bottom:1px solid #ddd;"); out.println("}");
 * 
 * out.println("tr:hover{"); out.println("background:#f1f1f1;");
 * out.println("}");
 * 
 * out.println("h1{"); out.println("margin-bottom:20px;"); out.println("}");
 * 
 * out.println("</style>");
 * 
 * out.println("</head>");
 * 
 * out.println("<body>");
 * 
 * out.println("<h1>My Leave Records</h1>");
 * 
 * out.println("<table>");
 * 
 * out.println("<tr>"); out.println("<th>Leave Type</th>");
 * out.println("<th>From Date</th>"); out.println("<th>To Date</th>");
 * out.println("<th>Reason</th>"); out.println("<th>Status</th>");
 * out.println("</tr>");
 * 
 * while (rs.next()) {
 * 
 * out.println("<tr>");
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
 * out.println("<td>"); out.println(rs.getString("status"));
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
 * } catch (Exception e) {
 * 
 * e.printStackTrace();
 * 
 * out.println(e);
 * 
 * }
 * 
 * }
 * 
 * }
 */
package org.tech.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/viewLeaveserv")
public class viewLeaveserv extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

//            response.sendRedirect("login.html");
            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        try {

            Connection con =
                    DBconnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "select * from leaves where user_id=?");

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            request.setAttribute("data", rs);

            request.getRequestDispatcher("viewleave.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e);

        }

    }

}