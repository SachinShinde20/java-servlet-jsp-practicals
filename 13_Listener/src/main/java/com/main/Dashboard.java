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

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("username") == null) {
			response.sendRedirect("login");
			return;
		}

		String username = (String) session.getAttribute("username");
		String email = (String) session.getAttribute("email");

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html><head><title>Dashboard</title></head><body>");
		out.println("<h1>Welcome, " + escapeHtml(username) + "</h1>");
		if (email != null) {
			out.println("<p>Email: " + escapeHtml(email) + "</p>");
		}
		out.println("<p>Active sessions: " + ActiveUsers.getActiveUsers() + "</p>");
		out.println("<a href=\"logout\">Logout</a>");
		out.println("</body></html>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	private String escapeHtml(String input) {
		return input
				.replace("&", "&")
				.replace("<", "<")
				.replace(">", ">")
				.replace("\"", "\"");
	}
}