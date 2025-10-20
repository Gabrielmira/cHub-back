package com.example.combohub.controller;

import com.example.combohub.model.Favorite;
import com.example.combohub.model.User;
import com.example.combohub.model.Combo;
import com.example.combohub.dto.FavoriteDTO;
import com.example.combohub.dto.DTOMapper;
import com.example.combohub.service.FavoriteService;
import com.example.combohub.service.UserService;
import com.example.combohub.service.ComboService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "http://localhost:5173")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserService userService;
    private final ComboService comboService;

    public FavoriteController(FavoriteService favoriteService, UserService userService, ComboService comboService) {
        this.favoriteService = favoriteService;
        this.userService = userService;
        this.comboService = comboService;
    }

    @GetMapping("/user/{userId}")
    public List<FavoriteDTO> getFavoritesByUser(@PathVariable Long userId) {
        Optional<User> user = userService.findById(userId);
        return user.map(u -> favoriteService.getFavoritesByUser(u)
                .stream()
                .map(DTOMapper::toFavoriteDTO)
                .collect(Collectors.toList())
        ).orElse(List.of());
    }



    @PostMapping
    public FavoriteDTO addFavorite(@RequestParam Long userId, @RequestParam Long comboId) {
        User user = userService.findById(userId).orElseThrow();
        Combo combo = comboService.getComboById(comboId).orElseThrow();
        Favorite favorite = favoriteService.addFavorite(user, combo);
        return DTOMapper.toFavoriteDTO(favorite);
    }

    @DeleteMapping
    public void removeFavorite(@RequestParam Long userId, @RequestParam Long comboId) {
        User user = userService.findById(userId).orElseThrow();
        Combo combo = comboService.getComboById(comboId).orElseThrow();
        favoriteService.removeFavorite(user, combo);
    }
}
