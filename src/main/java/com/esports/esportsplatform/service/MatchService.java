package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Match;
import com.esports.esportsplatform.entity.MatchStatus;
import java.util.List;
import java.util.Optional;

public interface MatchService {
    List<Match> findAll();
    Optional<Match> findById(Long id);
    Match save(Match match);
    void deleteById(Long id);
    List<Match> findByTournamentId(Long tournamentId);
    List<Match> findByStatus(MatchStatus status);
    List<Match> findByTeamId(Long teamId);
    Match startMatch(Long matchId);
    Match finishMatch(Long matchId, int team1Score, int team2Score, Long mvpPlayerId);
}