package com.esports.esportsplatform.service.impl;

import com.esports.esportsplatform.entity.Player;
import com.esports.esportsplatform.repository.PlayerRepository;
import com.esports.esportsplatform.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Override
    public List<Player> findAll() {
        return playerRepository.findAll();
    }

    @Override
    public Optional<Player> findById(Long id) {
        return playerRepository.findById(id);
    }

    @Override
    public Player save(Player player) {
        return playerRepository.save(player);
    }

    @Override
    public void deleteById(Long id) {
        playerRepository.deleteById(id);
    }

    @Override
    public Optional<Player> findByNickname(String nickname) {
        return playerRepository.findByNickname(nickname);
    }

    @Override
    public List<Player> findByTeamId(Long teamId) {
        return playerRepository.findByTeamId(teamId);
    }

    @Override
    public List<Player> findTopByRating(int limit) {
        // Упрощенно возвращаем топ-10 (или сколько есть)
        return playerRepository.findTop10ByOrderByRatingDesc();
    }

    @Override
    public List<Player> findTopByMvpCount(int limit) {
        return playerRepository.findTop5ByOrderByMvpCountDesc();
    }
}