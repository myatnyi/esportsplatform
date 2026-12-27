package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.entity.TournamentStatus;
import com.esports.esportsplatform.repository.TournamentRepository;
import com.esports.esportsplatform.service.impl.TournamentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TournamentServiceTest {

    @Mock
    private TournamentRepository tournamentRepository;

    @InjectMocks
    private TournamentServiceImpl tournamentService;

    private Tournament testTournament;

    @BeforeEach
    void setUp() {
        testTournament = new Tournament("The International", LocalDate.now(), LocalDate.now().plusDays(10), 1000000.0);
        testTournament.setId(1L);
        testTournament.setStatus(TournamentStatus.UPCOMING);
    }

    @Test
    void findAll_ShouldReturnAllTournaments() {
        when(tournamentRepository.findAll()).thenReturn(Arrays.asList(testTournament));

        List<Tournament> result = tournamentService.findAll();

        assertEquals(1, result.size());
        assertEquals("The International", result.get(0).getTitle());
        verify(tournamentRepository).findAll();
    }

    @Test
    void findById_WhenTournamentExists_ShouldReturnTournament() {
        when(tournamentRepository.findById(1L)).thenReturn(Optional.of(testTournament));

        Optional<Tournament> result = tournamentService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("The International", result.get().getTitle());
        verify(tournamentRepository).findById(1L);
    }

    @Test
    void save_ShouldReturnSavedTournament() {
        when(tournamentRepository.save(any(Tournament.class))).thenReturn(testTournament);

        Tournament result = tournamentService.save(testTournament);

        assertEquals("The International", result.getTitle());
        verify(tournamentRepository).save(testTournament);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(tournamentRepository).deleteById(1L);

        tournamentService.deleteById(1L);

        verify(tournamentRepository).deleteById(1L);
    }
}