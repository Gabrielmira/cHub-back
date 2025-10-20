package com.example.combohub.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ComboDTO {
    private Long id;
    private String game;
    private String characterName;
    private String title;
    private String description;
    private String buttonsSequence;
    private String difficulty;
    private Integer damage;
    private Integer favoritesCount;
    private LocalDateTime createdAt;
    private UserDTO user;
    private List<String> tags;

    public ComboDTO() {}

    public ComboDTO(Long id, String game, String characterName, String title, String description,
                    String buttonsSequence, String difficulty, Integer damage, Integer favoritesCount,
                    LocalDateTime createdAt, UserDTO user, List<String> tags) {
        this.id = id;
        this.game = game;
        this.characterName = characterName;
        this.title = title;
        this.description = description;
        this.buttonsSequence = buttonsSequence;
        this.difficulty = difficulty;
        this.damage = damage;
        this.favoritesCount = favoritesCount;
        this.createdAt = createdAt;
        this.user = user;
        this.tags = tags;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getButtonsSequence() {
        return buttonsSequence;
    }

    public void setButtonsSequence(String buttonsSequence) {
        this.buttonsSequence = buttonsSequence;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getDamage() {
        return damage;
    }

    public void setDamage(Integer damage) {
        this.damage = damage;
    }

    public Integer getFavoritesCount() {
        return favoritesCount;
    }

    public void setFavoritesCount(Integer favoritesCount) {
        this.favoritesCount = favoritesCount;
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

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}
