
/*
 * package org.tech.controller;
 * 
 * import jakarta.servlet.ServletException; import
 * jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*;
 * 
 * import java.io.IOException;
 * 
 * @WebServlet("/logoutServ") public class logoutServ extends HttpServlet {
 * 
 * protected void doGet(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * HttpSession session = request.getSession(false);
 * 
 * if(session != null) { session.invalidate(); }
 * 
 * response.sendRedirect("login.html"); } }
 */
package org.tech.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logoutServ")
public class logoutServ extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		// Get Session
		HttpSession session = request.getSession(false);

		// Destroy Session
		if (session != null) {

			session.removeAttribute("userId");

			session.removeAttribute("role");

			session.invalidate();
		}

		// Prevent Browser Cache
		response.setHeader("Cache-Control",
				"no-cache, no-store, must-revalidate");

		response.setHeader("Pragma", "no-cache");

		response.setDateHeader("Expires", 0);

		// Redirect to Login Page
		response.sendRedirect("login.html");
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}