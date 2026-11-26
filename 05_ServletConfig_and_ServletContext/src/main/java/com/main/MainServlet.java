package com.main;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(
			urlPatterns = { "/testservlet" }, 
			initParams = { 
					@WebInitParam(name = "uploadPath", value = "/uploads"),
					@WebInitParam(name = "maxFileSize", value = "10Mb") 
			}
		)
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Servlet Config
		ServletConfig servletConfig = getServletConfig();

		System.out.println("\nServlet Config: ");
		System.out.println(servletConfig.getInitParameter("uploadPath"));
		System.out.println(servletConfig.getInitParameter("maxFileSize"));

		// Servlet Context
		ServletContext servletContext = getServletContext();

		System.out.println("\nServlet Context: ");
		System.out.println(servletContext.getInitParameter("appName"));
		System.out.println(servletContext.getInitParameter("supportEmail"));
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
