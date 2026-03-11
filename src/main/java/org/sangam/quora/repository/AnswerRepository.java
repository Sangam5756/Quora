package org.sangam.quora.repository;

import org.sangam.quora.model.Answer;
import org.sangam.quora.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    
}
