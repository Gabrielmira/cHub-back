package com.example.combohub.repository;

import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComboRepository extends JpaRepository<Combo, Long> {
    List<Combo> findByUser(User user);
    List<Combo> findByGameContainingIgnoreCase(String game);
    List<Combo> findByCharacterNameContainingIgnoreCase(String characterName);
    List<Combo> findByTitleContainingIgnoreCaseOrCharacterNameContainingIgnoreCaseOrGameContainingIgnoreCase(
            String title, String characterName, String game);

}
