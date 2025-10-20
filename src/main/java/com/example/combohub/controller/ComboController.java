package com.example.combohub.controller;

import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import com.example.combohub.dto.ComboDTO;
import com.example.combohub.dto.DTOMapper;
import com.example.combohub.service.ComboService;
import com.example.combohub.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/combos")
@CrossOrigin(origins = "http://localhost:5173")
public class ComboController {

    private final ComboService comboService;
    private final UserService userService;

    public ComboController(ComboService comboService, UserService userService) {
        this.comboService = comboService;
        this.userService = userService;
    }

    @GetMapping("/getCombos")
    public List<ComboDTO> getAllCombos() {
        return comboService.getAllCombos()
                .stream()
                .map(DTOMapper::toComboDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Combo> getComboById(@PathVariable Long id) {
        Optional<Combo> combo = comboService.getComboById(id);
        if (combo.isPresent()) {
            return ResponseEntity.ok(combo.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/user/{userId}")
    public List<ComboDTO> getCombosByUser(@PathVariable Long userId) {
        Optional<User> user = userService.findById(userId);
        return user.map(comboService::getCombosByUser)
                .orElse(List.of())
                .stream()
                .map(DTOMapper::toComboDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/createCombo")
    public ComboDTO createCombo(@RequestBody Combo combo) {
        Combo savedCombo = comboService.createCombo(combo);
        return DTOMapper.toComboDTO(savedCombo);
    }

    @DeleteMapping("/{id}")
    public void deleteCombo(@PathVariable Long id) {
        comboService.deleteCombo(id);
    }

    @GetMapping("/search")
    public List<ComboDTO> searchCombos(@RequestParam String query) {
        return comboService.searchCombos(query)
                .stream()
                .map(DTOMapper::toComboDTO)
                .collect(Collectors.toList());
    }

}
