package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Rating;
import com.esports.esportsplatform.repository.RatingRepository;
import com.esports.esportsplatform.service.impl.RatingServiceImpl;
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
class RatingServiceTest {

    @Mock
    private RatingRepository ratingRepository;

    @InjectMocks
    private RatingServiceImpl ratingService;

    private Rating testRating;

    @BeforeEach
    void setUp() {
        testRating = new Rating();
        testRating.setId(1L);
        testRating.setPoints(1000);
        testRating.setWinRate(0.75);
        testRating.setMatchesPlayed(20);
    }

    @Test
    void findAll_ShouldReturnAllRatings() {
        when(ratingRepository.findAll()).thenReturn(Arrays.asList(testRating));

        List<Rating> result = ratingService.findAll();

        assertEquals(1, result.size());
        assertEquals(1000, result.get(0).getPoints());
        verify(ratingRepository).findAll();
    }

    @Test
    void findByTeamId_WhenExists_ShouldReturnRating() {
        when(ratingRepository.findByTeamId(1L)).thenReturn(Optional.of(testRating));

        Optional<Rating> result = ratingService.findByTeamId(1L);

        assertTrue(result.isPresent());
        assertEquals(1000, result.get().getPoints());
        verify(ratingRepository).findByTeamId(1L);
    }

    @Test
    void save_ShouldReturnSavedRating() {
        when(ratingRepository.save(any(Rating.class))).thenReturn(testRating);

        Rating result = ratingService.save(testRating);

        assertEquals(1000, result.getPoints());
        verify(ratingRepository).save(testRating);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(ratingRepository).deleteById(1L);

        ratingService.deleteById(1L);

        verify(ratingRepository).deleteById(1L);
    }
}