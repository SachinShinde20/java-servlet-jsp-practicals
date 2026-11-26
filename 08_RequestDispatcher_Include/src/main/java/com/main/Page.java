package com.main;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/page")
public class Page extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		RequestDispatcher headerDispatcher = request.getRequestDispatcher("/header");
		RequestDispatcher footerDispatcher = request.getRequestDispatcher("/footer");

		// Step 1: Include header output
		headerDispatcher.include(request, response);

		// Step 2: PageServlet writes its own content
		response.getWriter().println("<h3>Welcome to the Home Page</h3>");

		// Step 3: Include footer output
		footerDispatcher.include(request, response);
	}
}