package com.main;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("login.html").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		if ("admin".equals(username) && "admin@123".equals(password)) {
			HttpSession session = request.getSession(true);
			session.setAttribute("username", username);
			session.setAttribute("email", "admin@example.com");
			session.setAttribute("phone", "9123456780");
			session.setMaxInactiveInterval(60); // 1 minute

			response.sendRedirect("dashboard");
		} else {
			response.sendRedirect("login.html?error=invalid");
		}
	}
}