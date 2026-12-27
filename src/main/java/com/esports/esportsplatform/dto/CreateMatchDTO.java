package com.esports.esportsplatform.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class CreateMatchDTO {
    @NotNull(message = "ID турнира обязателен")
    private Long tournamentId;

    @NotNull(message = "ID первой команды обязателен")
    private Long team1Id;

    @NotNull(message = "ID второй команды обязателен")
    private Long team2Id;

    @NotNull(message = "Дата матча обязательна")
    private LocalDateTime matchDate;

    public Long getTournamentId() { return tournamentId; }
    public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
    public Long getTeam1Id() { return team1Id; }
    public void setTeam1Id(Long team1Id) { this.team1Id = team1Id; }
    public Long getTeam2Id() { return team2Id; }
    public void setTeam2Id(Long team2Id) { this.team2Id = team2Id; }
    public LocalDateTime getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDateTime matchDate) { this.matchDate = matchDate; }
}