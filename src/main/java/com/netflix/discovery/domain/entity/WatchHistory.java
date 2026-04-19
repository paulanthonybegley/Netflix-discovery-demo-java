package com.netflix.discovery.domain.entity;

import java.time.LocalDateTime;

public class WatchHistory {
    
    private Long id;
    private Long userId;
    private Long titleId;
    private Integer progressSeconds;
    private boolean completed;
    private LocalDateTime lastWatched;

    public WatchHistory() {}

    public WatchHistory(Long id, Long userId, Long titleId, Integer progressSeconds, boolean completed) {
        this.id = id;
        this.userId = userId;
        this.titleId = titleId;
        this.progressSeconds = progressSeconds;
        this.completed = completed;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getTitleId() { return titleId; }
    public void setTitleId(Long titleId) { this.titleId = titleId; }

    public Integer getProgressSeconds() { return progressSeconds; }
    public void setProgressSeconds(Integer progressSeconds) { this.progressSeconds = progressSeconds; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public LocalDateTime getLastWatched() { return lastWatched; }
    public void setLastWatched(LocalDateTime lastWatched) { this.lastWatched = lastWatched; }
}