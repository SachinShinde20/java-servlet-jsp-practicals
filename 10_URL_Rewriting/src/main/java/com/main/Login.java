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

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("login.html").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String user = request.getParameter("username");
		String password = request.getParameter("password");

		if ("admin".equals(user) && "admin@123".equals(password)) {

			HttpSession session = request.getSession();		
			String url = response.encodeURL(request.getContextPath() + "/dashboard");

			session.setAttribute("username", user);
			session.setAttribute("email", "admin@example.com");
			session.setAttribute("phone", "9123456780");

			session.setMaxInactiveInterval(60 * 15); // 15 min

			response.sendRedirect(url);

		} else {
			response.sendRedirect("login");
		}
	}
}
