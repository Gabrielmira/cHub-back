package com.example.combohub.dto;

import com.example.combohub.model.*;

import java.util.List;
import java.util.stream.Collectors;

public class DTOMapper {

    public static UserDTO toUserDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getProfilePicture(),
                user.getBio(),
                user.getCreatedAt()
        );
    }

    public static ComboDTO toComboDTO(Combo combo) {
        if (combo == null) return null;
        return new ComboDTO(
                combo.getId(),
                combo.getGame(),
                combo.getCharacterName(),
                combo.getTitle(),
                combo.getDescription(),
                combo.getButtonsSequence(),
                combo.getDifficulty(),
                combo.getDamage(),
                combo.getFavoritesCount() != null ? combo.getFavoritesCount() : 0,
                combo.getCreatedAt(),
                combo.getUser() != null ? toUserDTO(combo.getUser()) : null,
                combo.getTags() != null ? combo.getTags() : List.of()
        );
    }


    public static CommentDTO toCommentDTO(Comment comment) {
        return new CommentDTO(
                comment.getId(),
                comment.getText(),
                comment.getCreatedAt(),
                toUserDTO(comment.getUser()),
                comment.getCombo().getId()
        );
    }

    public static FavoriteDTO toFavoriteDTO(Favorite favorite) {
        return new FavoriteDTO(
                favorite.getId(),
                favorite.getCreatedAt(),
                toUserDTO(favorite.getUser()),
                toComboDTO(favorite.getCombo())
        );
    }
}
