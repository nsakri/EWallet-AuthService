package com.authservice.controller;

import com.authservice.controller.AuthController;
import com.authservice.dto.AuthRequest;
import com.authservice.model.User;
import com.authservice.service.UserService;
import com.authservice.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthControllerTest {
    @Mock
    private UserService userService;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private BCryptPasswordEncoder passwordEncoder;
    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @SuppressWarnings("deprecation")
    @Test
    void testRegister_Success() {
        AuthRequest request = new AuthRequest();
        request.setUsername("user1");
        request.setPassword("pass");
        when(userService.getUserByUsername("user1")).thenReturn(null);
        ResponseEntity<?> response = authController.register(request);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("User registered successfully", response.getBody());
    }

    @SuppressWarnings("deprecation")
    @Test
    void testRegister_UsernameExists() {
        AuthRequest request = new AuthRequest();
        request.setUsername("user1");
        request.setPassword("pass");
        when(userService.getUserByUsername("user1")).thenReturn(new User());
        ResponseEntity<?> response = authController.register(request);
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("Username already exists", response.getBody());
    }

    @Test
    void testLogin_Success() {
        AuthRequest request = new AuthRequest();
        request.setUsername("user1");
        request.setPassword("pass");
        User user = new User();
        user.setUsername("user1");
        user.setPassword("hashed");
        when(userService.getUserByUsername("user1")).thenReturn(user);
        when(passwordEncoder.matches("pass", "hashed")).thenReturn(true);
        when(jwtUtil.generateToken("user1")).thenReturn("token");
        ResponseEntity<?> response = authController.login(request);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
    }

    @Test
    void testLogin_InvalidCredentials() {
        AuthRequest request = new AuthRequest();
        request.setUsername("user1");
        request.setPassword("wrong");
        when(userService.getUserByUsername("user1")).thenReturn(null);
        ResponseEntity<?> response = authController.login(request);
        assertEquals(401, response.getStatusCodeValue());
        assertEquals("Invalid credentials", response.getBody());
    }
}