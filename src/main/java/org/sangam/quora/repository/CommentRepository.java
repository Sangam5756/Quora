package org.sangam.quora.repository;

import org.sangam.quora.model.Answer;
import org.sangam.quora.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    
}
