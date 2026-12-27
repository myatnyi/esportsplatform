package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateUserDTO;
import com.esports.esportsplatform.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void createUser_ShouldReturnCreatedUser() throws Exception {
        CreateUserDTO dto = new CreateUserDTO();
        dto.setEmail("newuser@esports.com");
        dto.setPassword("securePassword123");
        dto.setFirstName("Новый");
        dto.setLastName("Пользователь");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("newuser@esports.com"))
                .andExpect(jsonPath("$.firstName").value("Новый"));
    }

    @Test
    void createUser_WithExistingEmail_ShouldReturnBadRequest() throws Exception {
        CreateUserDTO dto = new CreateUserDTO();
        dto.setEmail("existing@esports.com");
        dto.setPassword("password123");
        dto.setFirstName("Тест");
        dto.setLastName("Тестов");

        // Первое создание
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());

        // Второе (должно упасть)
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteUser_ShouldReturnNoContent() throws Exception {
        com.esports.esportsplatform.entity.User user = new com.esports.esportsplatform.entity.User();
        user.setEmail("delete@esports.com");
        user.setPassword("password");
        user.setFirstName("Удалить");
        user.setLastName("Меня");
        user = userRepository.save(user);

        mockMvc.perform(delete("/api/users/{id}", user.getId()))
                .andExpect(status().isNoContent());
    }
}