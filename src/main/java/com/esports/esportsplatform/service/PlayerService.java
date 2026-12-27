package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Player;
import java.util.List;
import java.util.Optional;

public interface PlayerService {
    List<Player> findAll();
    Optional<Player> findById(Long id);
    Player save(Player player);
    void deleteById(Long id);
    Optional<Player> findByNickname(String nickname);
    List<Player> findByTeamId(Long teamId);
    List<Player> findTopByRating(int limit);
    List<Player> findTopByMvpCount(int limit);   
}