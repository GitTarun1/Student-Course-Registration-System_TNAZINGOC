package com.projects.StudentCourseRegistration.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class SecurityUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static String hashPassword(String plainPassword) {
        return encoder.encode(plainPassword);
    }

    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        try {
            return encoder.matches(plainPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }

    // Temporary main method to generate database seed hashes
    public static void main(String[] args) {
        System.out.println("admin123 -> " + hashPassword("admin123"));
        System.out.println("1234 -> " + hashPassword("1234"));
    }
}
