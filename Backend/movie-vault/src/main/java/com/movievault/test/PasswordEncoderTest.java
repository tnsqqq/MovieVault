package com.movievault.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderTest {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // Test password
        String rawPassword = "Test@123";
        
        // Encode password
        String encodedPassword = encoder.encode(rawPassword);
        
        System.out.println("Raw Password: " + rawPassword);
        System.out.println("Encoded Password: " + encodedPassword);
        
        // Verify password
        boolean matches = encoder.matches(rawPassword, encodedPassword);
        System.out.println("Password matches: " + matches);
        
        // Test with wrong password
        boolean wrongMatches = encoder.matches("wrongpassword", encodedPassword);
        System.out.println("Wrong password matches: " + wrongMatches);
    }
}