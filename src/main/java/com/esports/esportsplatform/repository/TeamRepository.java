package com.esports.esportsplatform.repository;

import com.esports.esportsplatform.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);
    List<Team> findByTagContainingIgnoreCase(String tag);
    
    @Query("SELECT DISTINCT t FROM Team t JOIN t.players p WHERE p.rating > :minRating")
    List<Team> findTeamsWithPlayersRatingAbove(Double minRating);
}