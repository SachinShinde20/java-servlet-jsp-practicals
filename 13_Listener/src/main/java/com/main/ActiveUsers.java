package com.main;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class ActiveUsers implements HttpSessionListener {

	private static final AtomicInteger activeSessions = new AtomicInteger(0);

	@Override
	public void sessionCreated(HttpSessionEvent event) {
		int count = activeSessions.incrementAndGet();
		System.out.println("Session created. Active sessions: " + count);
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent event) {
		int count = activeSessions.decrementAndGet();
		System.out.println("Session destroyed. Active sessions: " + count);
	}

	public static int getActiveUsers() {
		return activeSessions.get();
	}
}