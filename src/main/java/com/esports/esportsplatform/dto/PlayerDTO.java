package com.esports.esportsplatform.dto;

public class PlayerDTO {
    private Long id;
    private String nickname;
    private String realName;
    private Double rating;
    private Integer mvpCount;
    private Long teamId;
    private String teamName;

    public PlayerDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getMvpCount() { return mvpCount; }
    public void setMvpCount(Integer mvpCount) { this.mvpCount = mvpCount; }

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
}