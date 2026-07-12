package com.projects.StudentCourseRegistration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentCourseRegistrationApplication {

	public static void main(String[] args) {
		String url = System.getenv("SPRING_DATASOURCE_URL");
		String user = System.getenv("SPRING_DATASOURCE_USERNAME");
		String pass = System.getenv("SPRING_DATASOURCE_PASSWORD");
		
		System.out.println("=== SYSTEM ENV DIAGNOSTICS ===");
		System.out.println("SPRING_DATASOURCE_URL present: " + (url != null && !url.isEmpty()));
		System.out.println("SPRING_DATASOURCE_USERNAME present: " + (user != null && !user.isEmpty()));
		System.out.println("SPRING_DATASOURCE_PASSWORD present: " + (pass != null && !pass.isEmpty()));

		if (url != null && !url.isEmpty()) {
			System.out.println("Attempting pre-startup connection to: " + url);
			try {
				// Force load driver
				Class.forName("com.mysql.cj.jdbc.Driver");
				try (java.sql.Connection conn = java.sql.DriverManager.getConnection(url, user, pass)) {
					System.out.println("Pre-startup connection SUCCESSFUL! Database version: " + conn.getMetaData().getDatabaseProductVersion());
				}
			} catch (Exception e) {
				System.err.println("Pre-startup connection FAILED! Exact error:");
				e.printStackTrace();
			}
		} else {
			System.out.println("SPRING_DATASOURCE_URL env var is not set, falling back to application.properties defaults.");
		}
		System.out.println("==============================");

		try {
			SpringApplication.run(StudentCourseRegistrationApplication.class, args);
		} catch (Exception e) {
			System.err.println("=== APPLICATION STARTUP CRITICAL FAILURE ===");
			e.printStackTrace();
			// Print nested causes
			Throwable cause = e;
			int depth = 1;
			while (cause != null) {
				System.err.println("Cause level " + depth + ": " + cause.getClass().getName() + " - " + cause.getMessage());
				cause = cause.getCause();
				depth++;
			}
			System.err.println("===========================================");
			throw e;
		}
	}

}
