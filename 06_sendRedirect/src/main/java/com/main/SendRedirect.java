package com.main;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/submit")
public class SendRedirect extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String parameter = request.getParameter("ecommerse");
		
		if (parameter == null) {
			parameter = "";
		}

		String redirectUrl = switch (parameter) {
			case "amazon" -> "https://www.amazon.in";
			case "flipkart" -> "https://www.flipkart.com";
			case "myntra" -> "https://www.myntra.com";
			case "ajio" -> "https://www.ajio.com";
			case "meesho" -> "https://www.meesho.com";
			default -> request.getContextPath() + "/";
		};

		response.sendRedirect(redirectUrl);
	}
}