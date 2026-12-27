package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Player;
import com.esports.esportsplatform.repository.PlayerRepository;
import com.esports.esportsplatform.service.impl.PlayerServiceImpl;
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
class PlayerServiceTest {

    @Mock
    private PlayerRepository playerRepository;

    @InjectMocks
    private PlayerServiceImpl playerService;

    private Player testPlayer;

    @BeforeEach
    void setUp() {
        testPlayer = new Player("s1mple", "Александр Костылев");
        testPlayer.setId(1L);
        testPlayer.setRating(1600.0);
        testPlayer.setMvpCount(10);
    }

    @Test
    void findAll_ShouldReturnAllPlayers() {
        when(playerRepository.findAll()).thenReturn(Arrays.asList(testPlayer));

        List<Player> result = playerService.findAll();

        assertEquals(1, result.size());
        assertEquals("s1mple", result.get(0).getNickname());
        verify(playerRepository).findAll();
    }

    @Test
    void findById_WhenPlayerExists_ShouldReturnPlayer() {
        when(playerRepository.findById(1L)).thenReturn(Optional.of(testPlayer));

        Optional<Player> result = playerService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("s1mple", result.get().getNickname());
        verify(playerRepository).findById(1L);
    }

    @Test
    void findById_WhenPlayerNotExists_ShouldReturnEmpty() {
        when(playerRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Player> result = playerService.findById(999L);

        assertFalse(result.isPresent());
        verify(playerRepository).findById(999L);
    }

    @Test
    void save_ShouldReturnSavedPlayer() {
        when(playerRepository.save(any(Player.class))).thenReturn(testPlayer);

        Player result = playerService.save(testPlayer);

        assertEquals("s1mple", result.getNickname());
        verify(playerRepository).save(testPlayer);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(playerRepository).deleteById(1L);

        playerService.deleteById(1L);

        verify(playerRepository).deleteById(1L);
    }
}