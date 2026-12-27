package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Rating;
import java.util.List;
import java.util.Optional;

public interface RatingService {
    List<Rating> findAll();
    Optional<Rating> findById(Long id);
    Optional<Rating> findByTeamId(Long teamId);
    Rating save(Rating rating);
    void deleteById(Long id);
    List<Rating> findTopByPoints(int limit);
    void recalculateForTeam(Long teamId);
}