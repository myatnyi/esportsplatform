package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreatePlayerDTO;
import com.esports.esportsplatform.entity.Player;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.repository.MatchRepository;
import com.esports.esportsplatform.repository.PlayerRepository;
import com.esports.esportsplatform.repository.RatingRepository;
import com.esports.esportsplatform.repository.TeamRepository;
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
@AutoConfigureMockMvc(addFilters = false) // Отключаем секьюрити для тестов
@Transactional
@WithMockUser(username = "admin@esports.com", roles = {"USER"})
class PlayerControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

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
        
        testTeam = new Team("Team Liquid", "TL");
        testTeam = teamRepository.save(testTeam);
    }

    @Test
    void createPlayer_ShouldReturnCreatedPlayer() throws Exception {
        CreatePlayerDTO dto = new CreatePlayerDTO();
        dto.setNickname("EliGE");
        dto.setRealName("Джонатан Яблоновски");
        dto.setTeamId(testTeam.getId());

        mockMvc.perform(post("/api/players")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nickname").value("EliGE"))
                .andExpect(jsonPath("$.teamName").value("Team Liquid"));
    }

    @Test
    void getPlayerById_WhenExists_ShouldReturnPlayer() throws Exception {
        Player player = new Player("Twistzz", "Рассел Ван Дулкен");
        player.setTeam(testTeam);
        player = playerRepository.save(player);

        mockMvc.perform(get("/api/players/{id}", player.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(player.getId()))
                .andExpect(jsonPath("$.nickname").value("Twistzz"));
    }

    @Test
    void deletePlayer_ShouldReturnNoContent() throws Exception {
        Player player = new Player("NAF", "Кит Маркович");
        player.setTeam(testTeam);
        player = playerRepository.save(player);

        mockMvc.perform(delete("/api/players/{id}", player.getId()))
                .andExpect(status().isNoContent());
    }
}