package com.esports.esportsplatform.service.impl;

import com.esports.esportsplatform.entity.Match;
import com.esports.esportsplatform.entity.MatchStatus;
import com.esports.esportsplatform.repository.MatchRepository;
import com.esports.esportsplatform.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MatchServiceImpl implements MatchService {

    @Autowired
    private MatchRepository matchRepository;

    @Override
    public List<Match> findAll() {
        return matchRepository.findAll();
    }

    @Override
    public Optional<Match> findById(Long id) {
        return matchRepository.findById(id);
    }

    @Override
    public Match save(Match match) {
        return matchRepository.save(match);
    }

    @Override
    public void deleteById(Long id) {
        matchRepository.deleteById(id);
    }

    @Override
    public List<Match> findByTournamentId(Long tournamentId) {
        return matchRepository.findByTournamentId(tournamentId);
    }

    @Override
    public List<Match> findByStatus(MatchStatus status) {
        return matchRepository.findByStatus(status);
    }

    @Override
    public List<Match> findByTeamId(Long teamId) {
        return matchRepository.findAllMatchesByTeamId(teamId);
    }

    @Override
    public Match startMatch(Long matchId) {
        return null;
    }

    @Override
    public Match finishMatch(Long matchId, int team1Score, int team2Score, Long mvpPlayerId) {
        return null;
    }
}