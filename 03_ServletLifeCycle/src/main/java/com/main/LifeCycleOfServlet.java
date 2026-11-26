package com.main;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/callservice")
public class LifeCycleOfServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public LifeCycleOfServlet() {
        super();
		System.out.println("\n Servlet Object is Created...");
    }

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		System.out.println("\n init() Method is Called...");
	}
	
	@Override
	public void destroy() {
		super.destroy();
		System.out.println("\n destroy() Method is Called...");
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("\n doGet() Method is Called...");
		
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		writer.write("""
					<!DOCTYPE html>
					<html>
					<head>
					<meta charset="UTF-8">
					<title>Servlet Life Cycle</title>
					</head>
					<body>
						<h1>Servlet Life Cycle</h1>
					</body>
					</html>
				""");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
