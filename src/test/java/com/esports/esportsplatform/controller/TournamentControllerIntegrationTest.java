package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateTournamentDTO;
import com.esports.esportsplatform.repository.TournamentRepository;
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

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
class TournamentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private TournamentRepository tournamentRepository;

    @BeforeEach
    void setUp() {
        tournamentRepository.deleteAll();
    }

    @Test
    void createTournament_ShouldReturnCreatedTournament() throws Exception {
        CreateTournamentDTO dto = new CreateTournamentDTO();
        dto.setTitle("The International 2024");
        dto.setStartDate(LocalDate.of(2024, 9, 1));
        dto.setEndDate(LocalDate.of(2024, 9, 15));
        dto.setPrizePool(2000000.0);

        mockMvc.perform(post("/api/tournaments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("The International 2024"))
                .andExpect(jsonPath("$.status").value("UPCOMING"));
    }

    @Test
    void getAllTournaments_ShouldReturnEmptyList() throws Exception {
        mockMvc.perform(get("/api/tournaments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}