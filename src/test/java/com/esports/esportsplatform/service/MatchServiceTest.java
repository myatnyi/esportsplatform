package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Match;
import com.esports.esportsplatform.entity.MatchStatus;
import com.esports.esportsplatform.repository.MatchRepository;
import com.esports.esportsplatform.service.impl.MatchServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MatchServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private MatchServiceImpl matchService;

    private Match testMatch;

    @BeforeEach
    void setUp() {
        testMatch = new Match();
        testMatch.setId(1L);
        testMatch.setMatchDate(LocalDateTime.now());
        testMatch.setStatus(MatchStatus.SCHEDULED);
    }

    @Test
    void findAll_ShouldReturnAllMatches() {
        when(matchRepository.findAll()).thenReturn(Arrays.asList(testMatch));

        List<Match> result = matchService.findAll();

        assertEquals(1, result.size());
        assertEquals(MatchStatus.SCHEDULED, result.get(0).getStatus());
        verify(matchRepository).findAll();
    }

    @Test
    void findById_WhenMatchExists_ShouldReturnMatch() {
        when(matchRepository.findById(1L)).thenReturn(Optional.of(testMatch));

        Optional<Match> result = matchService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(MatchStatus.SCHEDULED, result.get().getStatus());
        verify(matchRepository).findById(1L);
    }

    @Test
    void save_ShouldReturnSavedMatch() {
        when(matchRepository.save(any(Match.class))).thenReturn(testMatch);

        Match result = matchService.save(testMatch);

        assertNotNull(result);
        verify(matchRepository).save(testMatch);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(matchRepository).deleteById(1L);

        matchService.deleteById(1L);

        verify(matchRepository).deleteById(1L);
    }
}