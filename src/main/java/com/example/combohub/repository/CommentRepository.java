package com.example.combohub.repository;

import com.example.combohub.model.Comment;
import com.example.combohub.model.Combo;
import com.example.combohub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByCombo(Combo combo);

    List<Comment> findByUser(User user);
}
