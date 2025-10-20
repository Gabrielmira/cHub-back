package com.example.combohub.dto;

import java.time.LocalDateTime;

public class FavoriteDTO {
    private Long id;
    private LocalDateTime createdAt;
    private UserDTO user;
    private ComboDTO combo;

    public FavoriteDTO() {}

    public FavoriteDTO(Long id, LocalDateTime createdAt, UserDTO user, ComboDTO combo) {
        this.id = id;
        this.createdAt = createdAt;
        this.user = user;
        this.combo = combo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public ComboDTO getCombo() {
        return combo;
    }

    public void setCombo(ComboDTO combo) {
        this.combo = combo;
    }
}
