package com.esports.esportsplatform.repository;

import com.esports.esportsplatform.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findByNickname(String nickname);
    List<Player> findByTeamId(Long teamId);
    
    List<Player> findTop10ByOrderByRatingDesc();
    
    List<Player> findTop5ByOrderByMvpCountDesc();

    @Query("SELECT p FROM Player p WHERE p.team.id = :teamId AND p.rating > (SELECT AVG(p2.rating) FROM Player p2)")
    List<Player> findAboveAveragePlayersInTeam(Long teamId);
}