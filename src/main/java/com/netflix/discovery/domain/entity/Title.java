package com.netflix.discovery.domain.entity;

import java.time.LocalDateTime;
import java.util.List;

public class Title {
    
    private Long id;
    private String type;
    private String title;
    private String synopsis;
    private Integer releaseYear;
    private Double rating;
    private LocalDateTime createdAt;
    private List<Category> categories;
    private List<Artwork> artworks;

    public Title() {}

    public Title(Long id, String type, String title, String synopsis, Integer releaseYear, Double rating) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.synopsis = synopsis;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }

    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }

    public boolean isMovie() { return "movie".equals(type); }
    public boolean isShow() { return "show".equals(type); }
}