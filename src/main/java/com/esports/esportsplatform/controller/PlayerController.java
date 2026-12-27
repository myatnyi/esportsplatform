package com.esports.esportsplatform.controller;

import com.esports.esportsplatform.dto.CreatePlayerDTO;
import com.esports.esportsplatform.dto.PlayerDTO;
import com.esports.esportsplatform.entity.Player;
import com.esports.esportsplatform.entity.Team;
import com.esports.esportsplatform.service.PlayerService;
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
@RequestMapping("/api/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;
    
    @Autowired
    private TeamService teamService;

    @GetMapping
    public ResponseEntity<List<PlayerDTO>> getAllPlayers() {
        List<Player> players = playerService.findAll();
        List<PlayerDTO> dtos = players.stream().map(this::convertToDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerDTO> getPlayerById(@PathVariable Long id) {
        return playerService.findById(id)
                .map(p -> ResponseEntity.ok(convertToDTO(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PlayerDTO> createPlayer(@Valid @RequestBody CreatePlayerDTO dto) {
        Optional<Team> team = teamService.findById(dto.getTeamId());
        if (team.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Player player = new Player();
        player.setNickname(dto.getNickname());
        player.setRealName(dto.getRealName());
        player.setTeam(team.get());
        
        Player saved = playerService.save(player);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Long id) {
        if (playerService.findById(id).isPresent()) {
            playerService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private PlayerDTO convertToDTO(Player player) {
        PlayerDTO dto = new PlayerDTO();
        dto.setId(player.getId());
        dto.setNickname(player.getNickname());
        dto.setRealName(player.getRealName());
        dto.setRating(player.getRating());
        dto.setMvpCount(player.getMvpCount());
        
        if (player.getTeam() != null) {
            dto.setTeamId(player.getTeam().getId());
            dto.setTeamName(player.getTeam().getName());
        }
        return dto;
    }
}