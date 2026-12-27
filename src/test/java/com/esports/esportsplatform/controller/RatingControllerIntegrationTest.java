package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.entity.Rating;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.repository.MatchRepository;
import com.esports.esportsplatform.repository.RatingRepository;
import com.esports.esportsplatform.repository.TeamRepository;
import com.esports.esportsplatform.repository.PlayerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
@ActiveProfiles("test")
class RatingControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private RatingRepository ratingRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private PlayerRepository playerRepository;

    private Team testTeam;

    @BeforeEach
    void setUp() {
        matchRepository.deleteAllInBatch();
        playerRepository.deleteAllInBatch();
        ratingRepository.deleteAllInBatch();
        teamRepository.deleteAllInBatch();
        
        testTeam = new Team("Astralis", "AST");
        testTeam = teamRepository.save(testTeam);
        
        Rating rating = new Rating(testTeam);
        rating.setPoints(500);
        ratingRepository.save(rating);
    }

    @Test
    void getRatingByTeamId_WhenExists_ShouldReturnRating() throws Exception {
        mockMvc.perform(get("/api/ratings/team/{teamId}", testTeam.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.teamName").value("Astralis"))
                .andExpect(jsonPath("$.points").value(500));
    }

    @Test
    void getRatingByTeamId_WhenNotExists_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/api/ratings/team/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAllRatings_ShouldReturnList() throws Exception {
        mockMvc.perform(get("/api/ratings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}