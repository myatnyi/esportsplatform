package com.esports.esportsplatform.service;

import com.esports.esportsplatform.entity.Team;
import java.util.List;
import java.util.Optional;

public interface TeamService {
    List<Team> findAll();
    Optional<Team> findById(Long id);
    Team save(Team team);
    void deleteById(Long id);
    Optional<Team> findByName(String name);
    List<Team> findByTag(String tag);
}