package com.movievault;

import com.movievault.controller.UserController;
import com.movievault.model.User;
import com.movievault.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

public class UserControllerTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSuccessfulLogin() {
        // Arrange
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setName("Test User");
        mockUser.setEmail("test@example.com");
        mockUser.setPassword("$2a$10$abcdefghijklmnopqrstuvwxyz"); // Mocked BCrypt hash

        Map<String, String> loginRequest = new HashMap<>();
        loginRequest.put("email", "test@example.com");
        loginRequest.put("password", "password123");

        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);

        // Act
        ResponseEntity<?> response = userController.loginUser(loginRequest);
        Map<String, Object> responseBody = (Map<String, Object>) response.getBody();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, responseBody.get("success"));
        assertEquals("Login successful", responseBody.get("message"));
        assertNotNull(responseBody.get("user"));
    }

    @Test
    public void testFailedLogin() {
        // Arrange
        Map<String, String> loginRequest = new HashMap<>();
        loginRequest.put("email", "nonexistent@example.com");
        loginRequest.put("password", "password123");

        when(userRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> response = userController.loginUser(loginRequest);
        Map<String, Object> responseBody = (Map<String, Object>) response.getBody();

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals(false, responseBody.get("success"));
        assertEquals("Invalid email or password", responseBody.get("message"));
    }

    @Test
    public void testSuccessfulRegistration() {
        // Arrange
        User userToRegister = new User();
        userToRegister.setName("New User");
        userToRegister.setEmail("new@example.com");
        userToRegister.setPassword("password123");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName("New User");
        savedUser.setEmail("new@example.com");
        savedUser.setPassword("$2a$10$abcdefghijklmnopqrstuvwxyz"); // Mocked BCrypt hash

        when(userRepository.existsByEmail("new@example.com")).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("$2a$10$abcdefghijklmnopqrstuvwxyz");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // Act
        ResponseEntity<?> response = userController.registerUser(userToRegister, null);
        Map<String, Object> responseBody = (Map<String, Object>) response.getBody();

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(true, responseBody.get("success"));
        assertEquals("User registered successfully", responseBody.get("message"));
        assertNotNull(responseBody.get("user"));
    }
}