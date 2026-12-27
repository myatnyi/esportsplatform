package com.esports.esportsplatform.repository;

import com.esports.esportsplatform.entity.Tournament;
import com.esports.esportsplatform.entity.TournamentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    List<Tournament> findByStatus(TournamentStatus status);
    List<Tournament> findByPrizePoolGreaterThan(Double amount);
    List<Tournament> findByTitleContainingIgnoreCase(String title);
}