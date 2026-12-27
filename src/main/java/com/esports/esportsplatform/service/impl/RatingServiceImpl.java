package com.esports.esportsplatform.service.impl;

import com.esports.esportsplatform.entity.Rating;
import com.esports.esportsplatform.repository.RatingRepository;
import com.esports.esportsplatform.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public List<Rating> findAll() {
        return ratingRepository.findAll();
    }

    @Override
    public Optional<Rating> findById(Long id) {
        return ratingRepository.findById(id);
    }

    @Override
    public Optional<Rating> findByTeamId(Long teamId) {
        return ratingRepository.findByTeamId(teamId);
    }

    @Override
    public Rating save(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public void deleteById(Long id) {
        ratingRepository.deleteById(id);
    }

    @Override
    public List<Rating> findTopByPoints(int limit) {
        return ratingRepository.findTop10ByOrderByPointsDesc();
    }

    @Override
    public void recalculateForTeam(Long teamId) {
    }
}