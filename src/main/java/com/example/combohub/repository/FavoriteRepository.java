package com.example.combohub.repository;

import com.example.combohub.model.Favorite;
import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    Optional<Favorite> findByUserAndCombo(User user, Combo combo);
}
