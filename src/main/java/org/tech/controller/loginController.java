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

@WebServlet("/loginController")
public class loginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	Connection conn;
	PreparedStatement stmt;
	
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try {
			conn = DBconnection.getConnection();
			stmt=conn.prepareStatement("select * from users where email=? and password=?");
			
			stmt.setString(1, email);
			stmt.setString(2,password);
			
			ResultSet rs = stmt.executeQuery();
			if(rs.next())
			{
				HttpSession session=request.getSession();
				
				session.setAttribute("userId", rs.getInt("id"));
				
				session.setAttribute("role", rs.getString("role"));
				
				String role=rs.getString("role");
				
				if(role.equalsIgnoreCase("admin"))
				{
					response.sendRedirect(
                            "admin.html");
				}
				else {
					response.sendRedirect("emp.html");
				}
			}
			else
			{
				 response.getWriter().println(
	                        "Invalid Email or Password");
			}
			
			
			
		}
		catch(Exception e)
		{
			out.print("error is"+e);
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}