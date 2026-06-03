package org.tech.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dbConnection.DBconnection;

@WebServlet("/empview")
public class empview extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			Connection con = DBconnection.getConnection();

			// ONLY employee data (no leave, no admin actions)
			String query = "SELECT * FROM users WHERE role='Employee'";

			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			out.println("<html><head>");

			out.println("<title>Employees</title>");

			out.println("<style>");
			out.println("body{font-family:Arial;background:#f4f5f7;padding:30px;}");
			out.println("h1{margin-bottom:20px;}");
			out.println("table{width:100%;border-collapse:collapse;background:white;}");
			out.println("th{background:#16233b;color:white;padding:15px;}");
			out.println("td{padding:14px;border-bottom:1px solid #ddd;text-align:center;}");
			out.println("tr:hover{background:#f1f1f1;}");
			out.println("</style>");

			out.println("</head><body>");

			out.println("<h1>Employee List</h1>");

			out.println("<table>");

			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Name</th>");
			out.println("<th>Email</th>");
			out.println("<th>Role</th>");
			out.println("</tr>");

			boolean found = false;

			while (rs.next()) {
				found = true;

				out.println("<tr>");
				out.println("<td>" + rs.getInt("id") + "</td>");
				out.println("<td>" + rs.getString("name") + "</td>");
				out.println("<td>" + rs.getString("email") + "</td>");
				out.println("<td>" + rs.getString("role") + "</td>");
				out.println("</tr>");
			}

			if (!found) {
				out.println("<tr><td colspan='4'>No employees found</td></tr>");
			}

			out.println("</table>");

			out.println("</body></html>");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}