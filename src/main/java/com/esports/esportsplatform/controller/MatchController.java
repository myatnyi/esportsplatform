package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateMatchDTO;
import com.esports.esportsplatform.dto.MatchDTO;
import com.esports.esportsplatform.entity.Match;
import com.esports.esportsplatform.entity.MatchStatus;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.service.MatchService;
import com.esports.esportsplatform.service.TeamService;
import com.esports.esportsplatform.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchService matchService;
    @Autowired
    private TeamService teamService;
    @Autowired
    private TournamentService tournamentService;

    @GetMapping
    public ResponseEntity<List<MatchDTO>> getAllMatches() {
        return ResponseEntity.ok(matchService.findAll().stream().map(this::convertToDTO).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchDTO> getMatchById(@PathVariable Long id) {
        return matchService.findById(id)
                .map(m -> ResponseEntity.ok(convertToDTO(m)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MatchDTO> createMatch(@Valid @RequestBody CreateMatchDTO dto) {
        Optional<Tournament> tournament = tournamentService.findById(dto.getTournamentId());
        Optional<Team> team1 = teamService.findById(dto.getTeam1Id());
        Optional<Team> team2 = teamService.findById(dto.getTeam2Id());

        if (tournament.isEmpty() || team1.isEmpty() || team2.isEmpty()) {
            return ResponseEntity.badRequest().build(); // Неверные ID
        }

        Match match = new Match();
        match.setTournament(tournament.get());
        match.setTeam1(team1.get());
        match.setTeam2(team2.get());
        match.setMatchDate(dto.getMatchDate());
        match.setStatus(MatchStatus.SCHEDULED);

        Match saved = matchService.save(match);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        if (matchService.findById(id).isPresent()) {
            matchService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private MatchDTO convertToDTO(Match m) {
        MatchDTO dto = new MatchDTO();
        dto.setId(m.getId());
        if (m.getTournament() != null) {
            dto.setTournamentId(m.getTournament().getId());
            dto.setTournamentTitle(m.getTournament().getTitle());
        }
        if (m.getTeam1() != null) {
            dto.setTeam1Id(m.getTeam1().getId());
            dto.setTeam1Name(m.getTeam1().getName());
        }
        if (m.getTeam2() != null) {
            dto.setTeam2Id(m.getTeam2().getId());
            dto.setTeam2Name(m.getTeam2().getName());
        }
        dto.setMatchDate(m.getMatchDate());
        dto.setTeam1Score(m.getTeam1Score());
        dto.setTeam2Score(m.getTeam2Score());
        dto.setStatus(m.getStatus());
        if (m.getMvpPlayer() != null) {
            dto.setMvpPlayerId(m.getMvpPlayer().getId());
            dto.setMvpPlayerNickname(m.getMvpPlayer().getNickname());
        }
        return dto;
    }
}