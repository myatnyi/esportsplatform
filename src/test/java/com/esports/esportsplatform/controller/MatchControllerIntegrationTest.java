package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateMatchDTO;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.repository.MatchRepository;
import com.esports.esportsplatform.repository.TeamRepository;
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
import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
class MatchControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private TournamentRepository tournamentRepository;

    private Team team1;
    private Team team2;
    private Tournament tournament;

    @BeforeEach
    void setUp() {
        matchRepository.deleteAll();
        teamRepository.deleteAll();
        tournamentRepository.deleteAll();

        team1 = teamRepository.save(new Team("Team A", "TA"));
        team2 = teamRepository.save(new Team("Team B", "TB"));
        
        Tournament t = new Tournament("Test Cup", LocalDate.now(), LocalDate.now().plusDays(5), 1000.0);
        tournament = tournamentRepository.save(t);
    }

    @Test
    void createMatch_ShouldReturnCreatedMatch() throws Exception {
        CreateMatchDTO dto = new CreateMatchDTO();
        dto.setTournamentId(tournament.getId());
        dto.setTeam1Id(team1.getId());
        dto.setTeam2Id(team2.getId());
        dto.setMatchDate(LocalDateTime.now().plusDays(1));

        mockMvc.perform(post("/api/matches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.team1Name").value("Team A"))
                .andExpect(jsonPath("$.team2Name").value("Team B"))
                .andExpect(jsonPath("$.status").value("SCHEDULED"));
    }

    @Test
    void createMatch_WithInvalidTeamId_ShouldReturnBadRequest() throws Exception {
        CreateMatchDTO dto = new CreateMatchDTO();
        dto.setTournamentId(tournament.getId());
        dto.setTeam1Id(999L);
        dto.setTeam2Id(team2.getId());
        dto.setMatchDate(LocalDateTime.now().plusDays(1));

        mockMvc.perform(post("/api/matches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }
}