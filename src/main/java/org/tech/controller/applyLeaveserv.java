/*
 * package org.tech.controller;
 * 
 * import jakarta.servlet.ServletException; import
 * jakarta.servlet.annotation.WebServlet; import
 * jakarta.servlet.http.HttpServlet; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse; import
 * jakarta.servlet.http.HttpSession;
 * 
 * import java.io.IOException; import java.io.PrintWriter; import
 * java.sql.Connection; import java.sql.PreparedStatement;
 * 
 * import dbConnection.DBconnection;
 * 
 * @WebServlet("/applyleave") public class applyLeaveserv extends HttpServlet {
 * 
 * private static final long serialVersionUID = 1L;
 */

	/*protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			String leaveType = request.getParameter("leaveType");

			String fromDate = request.getParameter("fromDate");

			String toDate = request.getParameter("toDate");

			String reason = request.getParameter("reason");

			HttpSession session = request.getSession();

			Integer userId = (Integer) session.getAttribute("userId");

			if (userId == null) {

				out.print("User not logged in");
				return;
			}

			Connection conn = DBconnection.getConnection();

			PreparedStatement stmt = conn.prepareStatement(
					"insert into leaves(user_id,leave_type,from_date,to_date,reason) values(?,?,?,?,?)");

			stmt.setInt(1, userId);

			stmt.setString(2, leaveType);

			stmt.setDate(3, java.sql.Date.valueOf(fromDate));

			stmt.setDate(4, java.sql.Date.valueOf(toDate));

			stmt.setString(5, reason);

			int i = stmt.executeUpdate();

			if (i > 0) {

				out.print("Leave Applied Successfully");

			} else {

				out.print("Leave Application Failed");
			}

		}

		catch (Exception e) {

			out.print("Error is : " + e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}*/
package org.tech.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

import dbConnection.DBconnection;

@WebServlet("/applyleave")
public class applyLeaveserv extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			String leaveType = request.getParameter("leaveType");

			String fromDate = request.getParameter("fromDate");

			String toDate = request.getParameter("toDate");

			String reason = request.getParameter("reason");

			// Date Validation
			LocalDate from = LocalDate.parse(fromDate);

			LocalDate to = LocalDate.parse(toDate);

			LocalDate today = LocalDate.now();

			// Past Date Check
			if (from.isBefore(today)) {

				out.print("From Date cannot be in past");

				return;
			}

			// To Date Validation
			if (to.isBefore(from)) {

				out.print("To Date must be after From Date");

				return;
			}

			// Session
			HttpSession session = request.getSession();

			Integer userId = (Integer) session.getAttribute("userId");

			if (userId == null) {

				out.print("User not logged in");

				return;
			}

			// Database Connection
			Connection conn = DBconnection.getConnection();

			PreparedStatement stmt = conn.prepareStatement(
					"insert into leaves(user_id,leave_type,from_date,to_date,reason) values(?,?,?,?,?)");

			stmt.setInt(1, userId);

			stmt.setString(2, leaveType);

			stmt.setDate(3, java.sql.Date.valueOf(fromDate));

			stmt.setDate(4, java.sql.Date.valueOf(toDate));

			stmt.setString(5, reason);

			int i = stmt.executeUpdate();

			if (i > 0) {

				out.print("Leave Applied Successfully");

			} else {

				out.print("Leave Application Failed");
			}

		}

		catch (Exception e) {

			out.print("Error is : " + e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}