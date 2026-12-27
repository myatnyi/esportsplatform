package com.esports.esportsplatform.config;

import com.esports.esportsplatform.entity.*;
import com.esports.esportsplatform.repository.*;
import com.esports.esportsplatform.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("!test")
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private PlayerRepository playerRepository;
    @Autowired
    private TournamentRepository tournamentRepository;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private RatingRepository ratingRepository;
    @Autowired 
    private UserService userService;
    @Autowired 
    private PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) throws Exception {
        if (userService.findAll().size() == 0) {
            User admin = new User();
            admin.setEmail("admin@esports.com");
            admin.setPassword(passwordEncoder.encode("password123")); 
            admin.setFirstName("Администратор");
            admin.setLastName("Платформы");
            admin.setCreatedAt(java.time.LocalDateTime.now());

            userService.save(admin);
            System.out.println("Тестовый пользователь создан: admin@esports.com / password123");
        }

        if (teamRepository.count() > 0) {
            System.out.println("Тестовые данные уже существуют, пропускаем загрузку.");
            return;
        }

        Team navi = new Team("Natus Vincere", "NAVI");
        Team faze = new Team("FaZe Clan", "FAZE");
        Team g2 = new Team("G2 Esports", "G2");
        
        teamRepository.saveAll(List.of(navi, faze, g2));

        Player s1mple = new Player("s1mple", "Александр Костылев");
        s1mple.setTeam(navi);
        s1mple.setRating(1600.5);
        s1mple.setMvpCount(12);

        Player electronic = new Player("electronic", "Денис Шарипов");
        electronic.setTeam(navi);
        electronic.setRating(1550.0);
        electronic.setMvpCount(5);

        Player broky = new Player("broky", "Хельвис Саука");
        broky.setTeam(faze);
        broky.setRating(1520.0);
        broky.setMvpCount(3);

        playerRepository.saveAll(List.of(s1mple, electronic, broky));

        Rating naviRating = new Rating(navi);
        naviRating.setPoints(1000);
        naviRating.setWinRate(0.85);

        Rating fazeRating = new Rating(faze);
        fazeRating.setPoints(850);
        fazeRating.setWinRate(0.70);

        ratingRepository.saveAll(List.of(naviRating, fazeRating));

        Tournament major = new Tournament("CS2 Major 2024", LocalDate.now(), LocalDate.now().plusDays(14), 1000000.0);
        major.setStatus(TournamentStatus.ONGOING);
        tournamentRepository.save(major);

        Match match = new Match(major, navi, faze, LocalDateTime.now().plusDays(1));
        match.setStatus(MatchStatus.SCHEDULED);
        matchRepository.save(match);

        System.out.println("Тестовые данные для киберспорта успешно загружены!");
    }
}
