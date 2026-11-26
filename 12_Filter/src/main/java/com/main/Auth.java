package com.main;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/dashboard")
public class Auth extends HttpFilter implements Filter {
	private static final long serialVersionUID = 1L;

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		// Authenticating User
		HttpServletRequest httpServletRequest = (HttpServletRequest) request;
		HttpServletResponse httpServletResponse = (HttpServletResponse) response;
		
		HttpSession session = httpServletRequest.getSession(false);
		
		if (session == null || session.getAttribute("username") == null) {
			httpServletResponse.sendRedirect("login");
			return;
		}
		
		System.out.println("\nUser "+ session.getAttribute("username") +" is valid user.");
		System.out.println("Befor Executing Servlet: "+LocalTime.now());

		chain.doFilter(request, response);
		
		System.out.println("After Executing Servlet: "+LocalTime.now());
	}
}
