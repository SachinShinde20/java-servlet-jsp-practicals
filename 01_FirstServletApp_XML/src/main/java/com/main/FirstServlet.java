package com.main;

import java.io.IOException;
import java.io.PrintWriter;

import org.apache.tomcat.jakartaee.bcel.classfile.ClassFormatException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ClassFormatException, IOException {
		PrintWriter writer = response.getWriter();
		response.setContentType("text/html");
		writer.write("""
					<!DOCTYPE html>
					<html>
					<head>
					<meta charset="UTF-8">
					<title>Fisrt Servlet</title>
					</head>
					<body>
							
						<h1>First Servlet is Called...</h1>
														
					</body>
					</html>
				""");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
