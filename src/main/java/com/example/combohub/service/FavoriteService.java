package com.example.combohub.service;

import com.example.combohub.model.Favorite;
import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import com.example.combohub.repository.FavoriteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;

    public FavoriteService(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }

    public List<Favorite> getFavoritesByUser(User user) {
        return favoriteRepository.findByUser(user);
    }

    public Favorite addFavorite(User user, Combo combo) {
        Optional<Favorite> existing = favoriteRepository.findByUserAndCombo(user, combo);
        if (existing.isPresent()) {
            throw new RuntimeException("Combo já favoritado por este usuário");
        }
        return favoriteRepository.save(new Favorite(user, combo));
    }

    public void removeFavorite(User user, Combo combo) {
        Optional<Favorite> existing = favoriteRepository.findByUserAndCombo(user, combo);
        existing.ifPresent(favoriteRepository::delete);
    }
}
