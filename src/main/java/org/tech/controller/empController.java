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
import java.sql.ResultSet;

import dbConnection.DBconnection;

@WebServlet("/empController")
public class empController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");

		PrintWriter out = response.getWriter();

		int totalLeaves = 0;
		int pendingLeaves = 0;
		int approvedLeaves = 0;

		try {

			Connection conn = DBconnection.getConnection();

			// Get Logged-in User ID from Session
			HttpSession session = request.getSession();

			int userId = (int) session.getAttribute("userId");

			// Total Leaves
			PreparedStatement ps1 = conn.prepareStatement(
					"SELECT COUNT(*) FROM leaves WHERE user_id=?");

			ps1.setInt(1, userId);

			ResultSet rs1 = ps1.executeQuery();

			if (rs1.next()) {
				totalLeaves = rs1.getInt(1);
			}

			// Pending Leaves
			PreparedStatement ps2 = conn.prepareStatement(
					"SELECT COUNT(*) FROM leaves WHERE user_id=? AND status='Pending'");

			ps2.setInt(1, userId);

			ResultSet rs2 = ps2.executeQuery();

			if (rs2.next()) {
				pendingLeaves = rs2.getInt(1);
			}

			// Approved Leaves
			PreparedStatement ps3 = conn.prepareStatement(
					"SELECT COUNT(*) FROM leaves WHERE user_id=? AND status='Approved'");

			ps3.setInt(1, userId);

			ResultSet rs3 = ps3.executeQuery();

			if (rs3.next()) {
				approvedLeaves = rs3.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		// Send JSON Response
		out.print("{");
		out.print("\"total\":" + totalLeaves + ",");
		out.print("\"pending\":" + pendingLeaves + ",");
		out.print("\"approved\":" + approvedLeaves);
		out.print("}");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}