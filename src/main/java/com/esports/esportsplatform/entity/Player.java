package com.esports.esportsplatform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nickname;

    @Column(name = "real_name")
    private String realName;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    @Column(name = "rating")
    private Double rating;    

    @Column(name = "mvp_count")
    private Integer mvpCount;  

    @Column(name = "matches_played")
    private Integer matchesPlayed;  

    public Player() {}

    public Player(String nickname, String realName) {
        this.nickname = nickname;
        this.realName = realName;
        this.rating = 1500.0;     
        this.mvpCount = 0;
        this.matchesPlayed = 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }

    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getMvpCount() { return mvpCount; }
    public void setMvpCount(Integer mvpCount) { this.mvpCount = mvpCount; }

    public Integer getMatchesPlayed() { return matchesPlayed; }
    public void setMatchesPlayed(Integer matchesPlayed) { this.matchesPlayed = matchesPlayed; }
}