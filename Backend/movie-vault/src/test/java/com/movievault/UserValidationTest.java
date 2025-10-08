package com.movievault;

import com.movievault.model.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UserValidationTest {

    private Validator validator;

    @BeforeEach
    public void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidUser() {
        // Create a valid user
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setPassword("Password123@");
        user.setPhone("1234567890");

        // Validate the user
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        
        // Assert no violations
        assertTrue(violations.isEmpty(), "No validation errors expected for valid user");
    }

    @Test
    public void testInvalidEmail() {
        // Create a user with invalid email
        User user = new User();
        user.setName("John Doe");
        user.setEmail("invalid-email"); // Invalid email format
        user.setPassword("Password123@");
        user.setPhone("1234567890");

        // Validate the user
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        
        // Assert violations
        assertFalse(violations.isEmpty(), "Validation errors expected for invalid email");
        
        // Check specific error for email
        boolean hasEmailError = violations.stream()
            .anyMatch(violation -> "email".equals(violation.getPropertyPath().toString()) && 
                     violation.getMessage().contains("Email should be valid"));
        
        assertTrue(hasEmailError, "Should have validation error for invalid email");
    }

    @Test
    public void testWeakPassword() {
        // Create a user with weak password
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setPassword("weak"); // Too short, missing required characters
        user.setPhone("1234567890");

        // Validate the user
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        
        // Assert violations
        assertFalse(violations.isEmpty(), "Validation errors expected for weak password");
        
        // Check specific error for password
        boolean hasPasswordSizeError = violations.stream()
            .anyMatch(violation -> "password".equals(violation.getPropertyPath().toString()) && 
                     violation.getMessage().contains("at least 8 characters"));
        
        boolean hasPasswordPatternError = violations.stream()
            .anyMatch(violation -> "password".equals(violation.getPropertyPath().toString()) && 
                     violation.getMessage().contains("must contain"));
        
        assertTrue(hasPasswordSizeError || hasPasswordPatternError, 
                  "Should have validation error for weak password");
    }

    @Test
    public void testInvalidPhone() {
        // Create a user with invalid phone
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setPassword("Password123@");
        user.setPhone("123"); // Too short

        // Validate the user
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        
        // Assert violations
        assertFalse(violations.isEmpty(), "Validation errors expected for invalid phone");
        
        // Check specific error for phone
        boolean hasPhoneError = violations.stream()
            .anyMatch(violation -> "phone".equals(violation.getPropertyPath().toString()) && 
                     violation.getMessage().contains("must be 10 digits"));
        
        assertTrue(hasPhoneError, "Should have validation error for invalid phone number");
    }
}