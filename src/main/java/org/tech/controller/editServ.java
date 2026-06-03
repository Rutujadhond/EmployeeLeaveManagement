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

@WebServlet("/editServ")
public class editServ extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			int id = Integer.parseInt(request.getParameter("id"));

			Connection con = DBconnection.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM leaves WHERE id=?");

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				out.print("<form action='updateLeaveServ' method='post'>");
				out.println("<html>");
				out.println("<head>");
				out.println("<title>Edit Leave</title>");

				out.println("<style>");

				out.println("body{font-family:Arial;background:#f4f5f7;padding:40px;}");

				out.println(".container{width:500px;margin:auto;background:white;padding:30px;border-radius:10px;}");

				out.println("input,textarea{width:100%;padding:12px;margin-top:10px;margin-bottom:20px;}");

				out.println("button{background:#16233b;color:white;padding:12px 20px;border:none;cursor:pointer;}");

				out.println("</style>");

				out.println("</head>");

				out.println("<body>");

				out.println("<div class='container'>");

				out.println("<h2>Edit Leave</h2>");

				out.println("<form action='updateLeaveServ' method='post'>");

				out.println("<input type='hidden' name='id' value='" + rs.getInt("id") + "'>");

				out.println("<label>Leave Type</label>");

				out.println("<input type='text' name='leaveType' value='" + rs.getString("leave_type") + "'>");

				out.println("<label>From Date</label>");

				out.println("<input type='date' name='fromDate' value='" + rs.getString("from_date") + "'>");

				out.println("<label>To Date</label>");

				out.println("<input type='date' name='toDate' value='" + rs.getString("to_date") + "'>");

				out.println("<label>Reason</label>");

				out.println("<textarea name='reason'>" + rs.getString("reason") + "</textarea>");

				out.println("<button type='submit'>Update Leave</button>");

				out.println("</form>");

				out.println("</div>");

				out.println("</body>");
				out.println("</html>");

			}

		} catch (Exception e) {

			e.printStackTrace();
			out.println(e);

		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);

	}

}