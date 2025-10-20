package com.example.combohub.controller;

import com.example.combohub.model.Comment;
import com.example.combohub.model.Combo;
import com.example.combohub.dto.CommentDTO;
import com.example.combohub.dto.DTOMapper;
import com.example.combohub.model.User;
import com.example.combohub.service.CommentService;
import com.example.combohub.service.ComboService;
import com.example.combohub.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "http://localhost:5173")
public class CommentController {

    private final CommentService commentService;
    private final ComboService comboService;
    private final UserService userService;

    public CommentController(CommentService commentService, ComboService comboService, UserService userService) {
        this.commentService = commentService;
        this.comboService = comboService;
        this.userService = userService;
    }

    @GetMapping("/user/{userId}")
    public List<CommentDTO> getCommentsByUser(@PathVariable Long userId) {
        Optional<User> user = userService.findById(userId);
        return user.map(commentService::getCommentsByUser)
                .orElse(List.of())
                .stream()
                .map(DTOMapper::toCommentDTO)
                .toList();
    }

    @GetMapping("/{comboId}")
    public List<CommentDTO> getCommentsByCombo(@PathVariable Long comboId) {
        Optional<Combo> combo = comboService.getComboById(comboId);
        return combo.map(c -> commentService.getCommentsByCombo(c)
                .stream()
                .map(DTOMapper::toCommentDTO)
                .collect(Collectors.toList())
        ).orElse(List.of());
    }

    @PostMapping
    public CommentDTO addComment(@RequestBody Comment comment) {
        Comment savedComment = commentService.addComment(comment);
        return DTOMapper.toCommentDTO(savedComment);
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
    }
}
