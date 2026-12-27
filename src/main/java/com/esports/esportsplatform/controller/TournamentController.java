package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreateTournamentDTO;
import com.esports.esportsplatform.dto.TournamentDTO;
import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.entity.TournamentStatus;
import com.esports.esportsplatform.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    @Autowired
    private TournamentService tournamentService;

    @GetMapping
    public ResponseEntity<List<TournamentDTO>> getAllTournaments() {
        return ResponseEntity.ok(tournamentService.findAll().stream().map(this::convertToDTO).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentDTO> getTournamentById(@PathVariable Long id) {
        return tournamentService.findById(id)
                .map(t -> ResponseEntity.ok(convertToDTO(t)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TournamentDTO> createTournament(@Valid @RequestBody CreateTournamentDTO dto) {
        Tournament tournament = new Tournament();
        tournament.setTitle(dto.getTitle());
        tournament.setStartDate(dto.getStartDate());
        tournament.setEndDate(dto.getEndDate());
        tournament.setPrizePool(dto.getPrizePool());
        tournament.setStatus(TournamentStatus.UPCOMING); // По умолчанию

        Tournament saved = tournamentService.save(tournament);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTournament(@PathVariable Long id) {
        if (tournamentService.findById(id).isPresent()) {
            tournamentService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private TournamentDTO convertToDTO(Tournament t) {
        TournamentDTO dto = new TournamentDTO();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setStartDate(t.getStartDate());
        dto.setEndDate(t.getEndDate());
        dto.setPrizePool(t.getPrizePool());
        dto.setStatus(t.getStatus());
        return dto;
    }
}