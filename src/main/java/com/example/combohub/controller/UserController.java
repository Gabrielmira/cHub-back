package com.example.combohub.controller;

import com.example.combohub.model.User;
import com.example.combohub.dto.UserDTO;
import com.example.combohub.dto.DTOMapper;
import com.example.combohub.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/getUsers")
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(DTOMapper::toUserDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public Optional<UserDTO> getUserById(@PathVariable Long id) {
        return userService.findById(id).map(DTOMapper::toUserDTO);
    }

    @PostMapping("/register")
    public UserDTO registerUser(@RequestBody User user) {
        User newUser = userService.registerUser(user);
        return DTOMapper.toUserDTO(newUser);
    }

    @PostMapping("/login")
    public UserDTO loginUser(@RequestBody User user) {
        User loggedUser = userService.loginUser(user.getEmail(), user.getPassword());
        return DTOMapper.toUserDTO(loggedUser);
    }
}
