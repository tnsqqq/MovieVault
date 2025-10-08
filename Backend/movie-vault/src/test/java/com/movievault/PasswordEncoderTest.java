package com.movievault;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PasswordEncoderTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    public void testPasswordEncoder() {
        // Given
        String rawPassword = "password123";
        
        // When
        String encodedPassword = passwordEncoder.encode(rawPassword);
        
        // Then
        System.out.println("Raw password: " + rawPassword);
        System.out.println("Encoded password: " + encodedPassword);
        
        // Verify the password starts with BCrypt format
        assertTrue(encodedPassword.startsWith("$2a$") || 
                   encodedPassword.startsWith("$2b$") || 
                   encodedPassword.startsWith("$2y$"));
        
        // Verify the encoded password is different from the raw password
        assertNotEquals(rawPassword, encodedPassword);
        
        // Verify the raw password matches the encoded password using the encoder
        assertTrue(passwordEncoder.matches(rawPassword, encodedPassword));
        
        // Verify a wrong password doesn't match
        assertFalse(passwordEncoder.matches("wrongPassword", encodedPassword));
    }
}