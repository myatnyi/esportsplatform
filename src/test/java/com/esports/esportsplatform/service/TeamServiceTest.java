package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.repository.TeamRepository;
import com.esports.esportsplatform.service.impl.TeamServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeamServiceTest {

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private TeamServiceImpl teamService;

    private Team testTeam;

    @BeforeEach
    void setUp() {
        testTeam = new Team("Natus Vincere", "NAVI");
        testTeam.setId(1L);
    }

    @Test
    void findAll_ShouldReturnAllTeams() {
        when(teamRepository.findAll()).thenReturn(Arrays.asList(testTeam));

        List<Team> actualTeams = teamService.findAll();

        assertEquals(1, actualTeams.size());
        assertEquals("Natus Vincere", actualTeams.get(0).getName());
        verify(teamRepository).findAll();
    }

    @Test
    void findById_WhenTeamExists_ShouldReturnTeam() {
        when(teamRepository.findById(1L)).thenReturn(Optional.of(testTeam));

        Optional<Team> result = teamService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("NAVI", result.get().getTag());
        verify(teamRepository).findById(1L);
    }

    @Test
    void findById_WhenTeamNotExists_ShouldReturnEmpty() {
        when(teamRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Team> result = teamService.findById(999L);

        assertFalse(result.isPresent());
        verify(teamRepository).findById(999L);
    }

    @Test
    void save_ShouldReturnSavedTeam() {
        when(teamRepository.save(any(Team.class))).thenReturn(testTeam);

        Team result = teamService.save(testTeam);

        assertEquals("Natus Vincere", result.getName());
        verify(teamRepository).save(testTeam);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(teamRepository).deleteById(1L);

        teamService.deleteById(1L);

        verify(teamRepository).deleteById(1L);
    }
}