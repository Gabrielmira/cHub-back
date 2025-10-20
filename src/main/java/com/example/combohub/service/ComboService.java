package com.example.combohub.service;

import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import com.example.combohub.repository.ComboRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ComboService {

    private final ComboRepository comboRepository;

    public ComboService(ComboRepository comboRepository) {
        this.comboRepository = comboRepository;
    }

    public List<Combo> getAllCombos() {
        return comboRepository.findAll();
    }

    public List<Combo> getCombosByUser(User user) {
        return comboRepository.findByUser(user);
    }

    public Combo createCombo(Combo combo) {
        combo.setCreatedAt(LocalDateTime.now());
        return comboRepository.save(combo);
    }

    public Optional<Combo> getComboById(Long id) {
        return comboRepository.findById(id);
    }

    public void deleteCombo(Long id) {
        comboRepository.deleteById(id);
    }

    public List<Combo> searchCombos(String query) {
        return comboRepository.findByTitleContainingIgnoreCaseOrCharacterNameContainingIgnoreCaseOrGameContainingIgnoreCase(query, query, query);
    }

}
