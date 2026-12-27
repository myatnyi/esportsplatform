package com.esports.esportsplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePlayerDTO {
    @NotBlank(message = "Никнейм обязателен")
    private String nickname;

    private String realName;

    @NotNull(message = "ID команды обязателен")
    private Long teamId;

    public CreatePlayerDTO() {}

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }
}