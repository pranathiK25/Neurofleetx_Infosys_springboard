package com.neurofleetx.controller;

import com.neurofleetx.entity.User;
import com.neurofleetx.entity.UserRole;
import com.neurofleetx.repository.UserRepository;
import com.neurofleetx.util.PasswordEncoder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;
    private AuthController authController;

    @BeforeEach
    void setUp() {
        passwordEncoder = new PasswordEncoder();
        authController = new AuthController();
        ReflectionTestUtils.setField(authController, "userRepository", userRepository);
        ReflectionTestUtils.setField(authController, "passwordEncoder", passwordEncoder);
    }

    @Test
    void registerStoresBcryptHash() {
        when(userRepository.existsByEmail("jane@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Map<String, Object> request = new HashMap<>();
        request.put("name", "Jane Doe");
        request.put("email", "jane@example.com");
        request.put("password", "Jane1234");
        request.put("role", "CUSTOMER");

        ResponseEntity<?> response = authController.register(request);

        assertEquals(200, response.getStatusCode().value());
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        String storedPassword = captor.getValue().getPassword();
        assertTrue(storedPassword.startsWith("$2a$") || storedPassword.startsWith("$2b$") || storedPassword.startsWith("$2y$"));
        assertFalse(storedPassword.contains("Jane1234"));
        assertTrue(passwordEncoder.matches("Jane1234", storedPassword));
    }

    @Test
    void loginUpgradesLegacyPasswordHash() {
        User user = new User();
        user.setId(1L);
        user.setName("Legacy User");
        user.setEmail("legacy@example.com");
        user.setPassword("encoded_Secret123!");
        user.setRole(UserRole.CUSTOMER);
        user.setActive(true);
        when(userRepository.findByEmail("legacy@example.com")).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Map<String, String> request = new HashMap<>();
        request.put("email", "legacy@example.com");
        request.put("password", "Secret123!");

        ResponseEntity<?> response = authController.login(request);

        assertEquals(200, response.getStatusCode().value());
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        String storedPassword = captor.getValue().getPassword();
        assertFalse(passwordEncoder.isLegacyHash(storedPassword));
        assertTrue(passwordEncoder.matches("Secret123!", storedPassword));
    }

    @Test
    void loginDoesNotRewriteBcryptPasswordHash() {
        User user = new User();
        user.setId(2L);
        user.setName("Bcrypt User");
        user.setEmail("bcrypt@example.com");
        user.setPassword(passwordEncoder.encode("Secret123!"));
        user.setRole(UserRole.CUSTOMER);
        user.setActive(true);
        when(userRepository.findByEmail("bcrypt@example.com")).thenReturn(Optional.of(user));

        Map<String, String> request = new HashMap<>();
        request.put("email", "bcrypt@example.com");
        request.put("password", "Secret123!");

        ResponseEntity<?> response = authController.login(request);

        assertEquals(200, response.getStatusCode().value());
        verify(userRepository, never()).save(any(User.class));
    }
}
