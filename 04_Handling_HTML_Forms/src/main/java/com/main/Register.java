package com.main;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

@WebServlet("/submit")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().write("Please submit the form using POST.");
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// Fetching Data from request 
		request.setCharacterEncoding("UTF-8");

		String name = request.getParameter("studentName");
		String email = request.getParameter("email");
		String dob = request.getParameter("dob");
		String interviewTime = request.getParameter("interviewTime");
		String gender = request.getParameter("gender");
		String country = request.getParameter("country");

		String[] skills = request.getParameterValues("skills");
		String[] hobbies = request.getParameterValues("hobbies");

		String qualification = request.getParameter("qualification");
		String comments = request.getParameter("comments");
		String isAccepted = request.getParameter("accepted");
		
		// Displaying fetched data to user 
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter writer = response.getWriter();
        
		writer.write("""
				<!DOCTYPE html>
				<html>
				<head>
				<meta charset="UTF-8">
				<title>Registration Data</title>
				</head>
				<body>
			""");
	
        writer.println("<h2>Registration Received</h2>");
        writer.println("<p>Name: " + name + "</p>");
        writer.println("<p>Email: " + email + "</p>");
        writer.println("<p>Date of Birth: " + dob + "</p>");
        writer.println("<p>Interview Time: " + interviewTime + "</p>");
        writer.println("<p>Gender: " + gender + "</p>");
        writer.println("<p>Country: " + country + "</p>");
        writer.println("<p>Qualification: " + qualification + "</p>");
        writer.println("<p>Comments: " + comments + "</p>");

        writer.println("<p>Skills: " + Arrays.toString(skills) + "</p>");
        writer.println("<p>Hobbies: " + Arrays.toString(hobbies) + "</p>");
        writer.println("<p>Accepted: " + isAccepted + "</p>");
        
		writer.write("""													
				</body>
				</html>
			""");
    }
}
