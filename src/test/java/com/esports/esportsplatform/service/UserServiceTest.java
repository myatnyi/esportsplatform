package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.User;
import com.esports.esportsplatform.repository.UserRepository;
import com.esports.esportsplatform.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("test@esports.com");
        testUser.setPassword("password123");
        testUser.setFirstName("Тест");
        testUser.setLastName("Пользователь");
        testUser.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void saveNewUser_ShouldEncodePassword() {
        // Given (Подготовка)
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        User result = userService.save(testUser);

        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(testUser);
        assertEquals("test@esports.com", result.getEmail());
    }

    @Test
    void findByEmail_WhenUserExists_ShouldReturnUser() {
        when(userRepository.findByEmail("test@esports.com")).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.findByEmail("test@esports.com");

        assertTrue(result.isPresent());
        assertEquals("test@esports.com", result.get().getEmail());
        verify(userRepository).findByEmail("test@esports.com");
    }

    @Test
    void findByEmail_WhenUserNotExists_ShouldReturnEmpty() {
        when(userRepository.findByEmail("nonexistent@esports.com")).thenReturn(Optional.empty());

        Optional<User> result = userService.findByEmail("nonexistent@esports.com");

        assertFalse(result.isPresent());
        verify(userRepository).findByEmail("nonexistent@esports.com");
    }
}