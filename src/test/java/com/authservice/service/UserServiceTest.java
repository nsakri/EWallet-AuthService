package com.authservice.service;


import com.authservice.model.User;
import com.authservice.repository.UserRepository;
import com.authservice.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private BCryptPasswordEncoder passwordEncoder;
    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser() {
        String username = "user1";
        String password = "pass";
        String hashed = "hashed";
        when(passwordEncoder.encode(password)).thenReturn(hashed);
        User user = new User();
        user.setUsername(username);
        user.setPassword(hashed);
        when(userRepository.save(any(User.class))).thenReturn(user);
        User result = userService.registerUser(username, password);
        assertEquals(username, result.getUsername());
        assertEquals(hashed, result.getPassword());
    }

    @Test
    void testGetUserByUsername() {
        User user = new User();
        user.setUsername("user1");
        when(userRepository.findByUsername("user1")).thenReturn(Optional.of(user));
        User result = userService.getUserByUsername("user1");
        assertNotNull(result);
        assertEquals("user1", result.getUsername());
    }

    @Test
    void testGetUserByUsername_NotFound() {
        when(userRepository.findByUsername("user2")).thenReturn(Optional.empty());
        User result = userService.getUserByUsername("user2");
        assertNull(result);
    }
}
