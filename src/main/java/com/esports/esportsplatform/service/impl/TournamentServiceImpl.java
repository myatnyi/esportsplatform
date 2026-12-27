package com.esports.esportsplatform.service.impl;

import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.entity.TournamentStatus;
import com.esports.esportsplatform.repository.TournamentRepository;
import com.esports.esportsplatform.service.TournamentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TournamentServiceImpl implements TournamentService {

    @Autowired
    private TournamentRepository tournamentRepository;

    @Override
    public List<Tournament> findAll() {
        return tournamentRepository.findAll();
    }

    @Override
    public Optional<Tournament> findById(Long id) {
        return tournamentRepository.findById(id);
    }

    @Override
    public Tournament save(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    @Override
    public void deleteById(Long id) {
        tournamentRepository.deleteById(id);
    }

    @Override
    public List<Tournament> findByStatus(TournamentStatus status) {
        return tournamentRepository.findByStatus(status);
    }

    @Override
    public List<Tournament> findByPrizePoolGreaterThan(Double amount) {
        return tournamentRepository.findByPrizePoolGreaterThan(amount);
    }
}