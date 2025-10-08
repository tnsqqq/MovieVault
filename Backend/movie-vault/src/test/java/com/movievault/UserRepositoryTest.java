package com.movievault;

import com.movievault.model.User;
import com.movievault.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class UserRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByEmail() {
        // Create a test user
        User testUser = new User();
        testUser.setName("Repository Test User");
        testUser.setEmail("repo-test@example.com");
        testUser.setPassword("password123");
        
        // Save the user using the entity manager
        entityManager.persist(testUser);
        entityManager.flush();
        
        // Find the user by email using the repository
        Optional<User> foundUser = userRepository.findByEmail("repo-test@example.com");
        
        // Assert that the user was found
        assertTrue(foundUser.isPresent(), "User should be found by email");
        assertEquals("Repository Test User", foundUser.get().getName());
    }

    @Test
    public void testExistsByEmail() {
        // Create a test user
        User testUser = new User();
        testUser.setName("Exists Test User");
        testUser.setEmail("exists-test@example.com");
        testUser.setPassword("password123");
        
        // Save the user using the entity manager
        entityManager.persist(testUser);
        entityManager.flush();
        
        // Check if the user exists by email
        boolean exists = userRepository.existsByEmail("exists-test@example.com");
        boolean notExists = userRepository.existsByEmail("nonexistent@example.com");
        
        // Assert
        assertTrue(exists, "User should exist with the given email");
        assertFalse(notExists, "User should not exist with a non-existent email");
    }
}