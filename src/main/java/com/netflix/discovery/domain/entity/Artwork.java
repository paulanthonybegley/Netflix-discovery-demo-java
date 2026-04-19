package com.netflix.discovery.domain.entity;

public class Artwork {
    
    private Long id;
    private Long titleId;
    private String url;
    private Integer width;
    private Integer height;
    private String type;

    public Artwork() {}

    public Artwork(Long id, Long titleId, String url, Integer width, Integer height, String type) {
        this.id = id;
        this.titleId = titleId;
        this.url = url;
        this.width = width;
        this.height = height;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTitleId() { return titleId; }
    public void setTitleId(Long titleId) { this.titleId = titleId; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Integer getWidth() { return width; }
    public void setWidth(Integer width) { this.width = width; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}