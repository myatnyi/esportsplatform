package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.RatingDTO;
import com.esports.esportsplatform.entity.Rating;
import com.esports.esportsplatform.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @GetMapping
    public ResponseEntity<List<RatingDTO>> getAllRatings() {
        List<RatingDTO> dtos = ratingService.findTopByPoints(100).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<RatingDTO> getRatingByTeamId(@PathVariable Long teamId) {
        return ratingService.findByTeamId(teamId)
                .map(r -> ResponseEntity.ok(convertToDTO(r)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private RatingDTO convertToDTO(Rating rating) {
        RatingDTO dto = new RatingDTO();
        dto.setId(rating.getId());
        dto.setPoints(rating.getPoints());
        dto.setWinRate(rating.getWinRate());
        dto.setMatchesPlayed(rating.getMatchesPlayed());
        
        if (rating.getTeam() != null) {
            dto.setTeamId(rating.getTeam().getId());
            dto.setTeamName(rating.getTeam().getName());
        }
        return dto;
    }
}