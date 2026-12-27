package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.entity.TournamentStatus;
import java.util.List;
import java.util.Optional;

public interface TournamentService {
    List<Tournament> findAll();
    Optional<Tournament> findById(Long id);
    Tournament save(Tournament tournament);
    void deleteById(Long id);
    List<Tournament> findByStatus(TournamentStatus status);
    List<Tournament> findByPrizePoolGreaterThan(Double amount);
}