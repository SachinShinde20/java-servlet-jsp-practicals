package com.main;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class Dashboard extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

		if (session != null) {
			PrintWriter out = response.getWriter();
			out.print("<h1>Welcome To Dashboard</h1>");
			out.print("<h3>Username: " + session.getAttribute("username") + "</h3>");
			out.print("<h3>Email: " + session.getAttribute("email") + "</h3>");
			out.print("<h3>Password: " + session.getAttribute("phone") + "</h3>");
			out.print("<a href=\"logout\">logout</a>");

		} else {
			response.sendRedirect("login");
		}	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
