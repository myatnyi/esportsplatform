package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateTeamDTO;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.repository.PlayerRepository;
import com.esports.esportsplatform.repository.RatingRepository;
import com.esports.esportsplatform.repository.TeamRepository;
import com.esports.esportsplatform.repository.MatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc; // Новый импорт для SB4
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper; // Новый импорт для Jackson 3

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
@ActiveProfiles("test")
class TeamControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private MatchRepository matchRepository;

    @BeforeEach
    void setUp() {
        matchRepository.deleteAllInBatch();
        ratingRepository.deleteAllInBatch();
        playerRepository.deleteAllInBatch();
        teamRepository.deleteAllInBatch();
    }

    @Test
    void getAllTeams_ShouldReturnEmptyList() throws Exception {
        mockMvc.perform(get("/api/teams"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void createTeam_ShouldReturnCreatedTeam() throws Exception {
        CreateTeamDTO createTeamDTO = new CreateTeamDTO();
        createTeamDTO.setName("Team Spirit");
        createTeamDTO.setTag("TS");
        createTeamDTO.setLogoUrl("https://example.com/ts.png");

        mockMvc.perform(post("/api/teams")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createTeamDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Team Spirit"))
                .andExpect(jsonPath("$.tag").value("TS"));
    }

    @Test
    void getTeamById_WhenTeamExists_ShouldReturnTeam() throws Exception {
        Team team = new Team("G2 Esports", "G2");
        team = teamRepository.save(team);

        mockMvc.perform(get("/api/teams/{id}", team.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(team.getId()))
                .andExpect(jsonPath("$.name").value("G2 Esports"));
    }

    @Test
    void deleteTeam_ShouldReturnNoContent() throws Exception {
        Team team = new Team("FaZe Clan", "FAZE");
        team = teamRepository.save(team);

        mockMvc.perform(delete("/api/teams/{id}", team.getId()))
                .andExpect(status().isNoContent());
    }
}