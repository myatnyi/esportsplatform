package com.esports.esportsplatform.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateTeamDTO {
    @NotBlank(message = "Название команды обязательно")
    private String name;

    @NotBlank(message = "Тег команды обязателен")
    private String tag;

    private String logoUrl;

    public CreateTeamDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
}