package com.esports.esportsplatform.dto;

public class TeamDTO {
    private Long id;
    private String name;
    private String tag;
    private String logoUrl;
    private Integer ratingPoints;

    public TeamDTO() {}

    public TeamDTO(Long id, String name, String tag, String logoUrl, Integer ratingPoints) {
        this.id = id;
        this.name = name;
        this.tag = tag;
        this.logoUrl = logoUrl;
        this.ratingPoints = ratingPoints;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public Integer getRatingPoints() { return ratingPoints; }
    public void setRatingPoints(Integer ratingPoints) { this.ratingPoints = ratingPoints; }
}