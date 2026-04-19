package com.netflix.discovery.domain.entity;

import java.time.LocalDateTime;

public class UserList {
    
    private Long id;
    private Long userId;
    private Long titleId;
    private String listType;
    private LocalDateTime addedAt;

    public UserList() {}

    public UserList(Long id, Long userId, Long titleId, String listType) {
        this.id = id;
        this.userId = userId;
        this.titleId = titleId;
        this.listType = listType;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getTitleId() { return titleId; }
    public void setTitleId(Long titleId) { this.titleId = titleId; }

    public String getListType() { return listType; }
    public void setListType(String listType) { this.listType = listType; }

    public LocalDateTime getAddedAt() { return addedAt; }
    public void setAddedAt(LocalDateTime addedAt) { this.addedAt = addedAt; }
}