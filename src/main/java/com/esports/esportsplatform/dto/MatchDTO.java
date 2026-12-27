package com.esports.esportsplatform.dto;

import com.esports.esportsplatform.entity.MatchStatus;
import java.time.LocalDateTime;

public class MatchDTO {
    private Long id;
    private Long tournamentId;
    private String tournamentTitle;
    private Long team1Id;
    private String team1Name;
    private Long team2Id;
    private String team2Name;
    private LocalDateTime matchDate;
    private Integer team1Score;
    private Integer team2Score;
    private MatchStatus status;
    private Long mvpPlayerId;
    private String mvpPlayerNickname;

    public MatchDTO() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(Long tournamentId) {
        this.tournamentId = tournamentId;
    }

    public String getTournamentTitle() {
        return tournamentTitle;
    }

    public void setTournamentTitle(String tournamentTitle) {
        this.tournamentTitle = tournamentTitle;
    }

    public Long getTeam1Id() {
        return team1Id;
    }

    public void setTeam1Id(Long team1Id) {
        this.team1Id = team1Id;
    }

    public String getTeam1Name() {
        return team1Name;
    }

    public void setTeam1Name(String team1Name) {
        this.team1Name = team1Name;
    }

    public Long getTeam2Id() {
        return team2Id;
    }

    public void setTeam2Id(Long team2Id) {
        this.team2Id = team2Id;
    }

    public String getTeam2Name() {
        return team2Name;
    }

    public void setTeam2Name(String team2Name) {
        this.team2Name = team2Name;
    }

    public LocalDateTime getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDateTime matchDate) {
        this.matchDate = matchDate;
    }

    public Integer getTeam1Score() {
        return team1Score;
    }

    public void setTeam1Score(Integer team1Score) {
        this.team1Score = team1Score;
    }

    public Integer getTeam2Score() {
        return team2Score;
    }

    public void setTeam2Score(Integer team2Score) {
        this.team2Score = team2Score;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public void setStatus(MatchStatus status) {
        this.status = status;
    }

    public Long getMvpPlayerId() {
        return mvpPlayerId;
    }

    public void setMvpPlayerId(Long mvpPlayerId) {
        this.mvpPlayerId = mvpPlayerId;
    }

    public String getMvpPlayerNickname() {
        return mvpPlayerNickname;
    }

    public void setMvpPlayerNickname(String mvpPlayerNickname) {
        this.mvpPlayerNickname = mvpPlayerNickname;
    }
}