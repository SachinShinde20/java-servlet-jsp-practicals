package com.main;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("login.html").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		if ("admin".equals(username) && "admin@123".equals(password)) {
			
			Cookie name = new Cookie("username", username);
			Cookie language = new Cookie("language", "English");
			Cookie theam = new Cookie("Theam", "Dark");
		
	        name.setMaxAge(60 * 60);
	        name.setHttpOnly(true);
	        name.setSecure(true);
	        
	        language.setMaxAge(365 * 24 * 60 * 60);
	        theam.setMaxAge(365 * 24 * 60 * 60);
			
			response.addCookie(name);
			response.addCookie(language);
			response.addCookie(theam);

			response.sendRedirect("dashboard");
		}else {
			System.out.println(request.getContextPath() + "/login");
			response.sendRedirect(request.getContextPath() + "/login");
		}
	}
}
