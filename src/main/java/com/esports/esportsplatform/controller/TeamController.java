package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateTeamDTO;
import com.esports.esportsplatform.dto.TeamDTO;
import com.esports.esportsplatform.entity.Rating;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.service.RatingService;
import com.esports.esportsplatform.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @Autowired
    private RatingService ratingService;

    @GetMapping
    public ResponseEntity<List<TeamDTO>> getAllTeams() {
        List<Team> teams = teamService.findAll();
        List<TeamDTO> teamDTOs = teams.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(teamDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> getTeamById(@PathVariable Long id) {
        Optional<Team> team = teamService.findById(id);
        return team.map(value -> ResponseEntity.ok(convertToDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TeamDTO> createTeam(@Valid @RequestBody CreateTeamDTO createTeamDTO) {
        Team team = new Team();
        team.setName(createTeamDTO.getName());
        team.setTag(createTeamDTO.getTag());
        team.setLogoUrl(createTeamDTO.getLogoUrl());
        
        Team savedTeam = teamService.save(team);
        
        Rating rating = new Rating(savedTeam);
        ratingService.save(rating);

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedTeam));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        Optional<Team> team = teamService.findById(id);
        if (team.isPresent()) {
            teamService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<TeamDTO>> searchTeams(@RequestParam String tag) {
        List<Team> teams = teamService.findByTag(tag);
        List<TeamDTO> dtos = teams.stream().map(this::convertToDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    private TeamDTO convertToDTO(Team team) {
        TeamDTO dto = new TeamDTO();
        dto.setId(team.getId());
        dto.setName(team.getName());
        dto.setTag(team.getTag());
        dto.setLogoUrl(team.getLogoUrl());
        
        ratingService.findByTeamId(team.getId()).ifPresent(r -> dto.setRatingPoints(r.getPoints()));
        
        return dto;
    }
}