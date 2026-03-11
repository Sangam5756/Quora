package org.sangam.quora.controller;

import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.sangam.quora.custom_exception.ResourceNotFoundException;
import org.sangam.quora.dto.ApiResponse;
import org.sangam.quora.dto.QuestionCreateRequest;
import org.sangam.quora.model.Question;
import org.sangam.quora.model.User;
import org.sangam.quora.repository.QuestionRepository;
import org.sangam.quora.repository.UserRepository;
import org.sangam.quora.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/question")
@AllArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping
    public ResponseEntity<?> createQuestion(QuestionCreateRequest question) {
        return ResponseEntity.ok(new ApiResponse(questionService.createQuestion(question), "success", null, null));
    }

    @GetMapping
    public ResponseEntity<?> getQuestion() {
        return ResponseEntity.ok(new ApiResponse("Fetched all questions", "success", questionService.getAllQuestions(), null));
    }
    @GetMapping("/{userId}")
    public ResponseEntity<?> getQuestionById(@PathVariable Long userId) {
        return ResponseEntity.ok(new ApiResponse("question retrived successfully","failed",questionService.getQuestionById(userId),null));

    }


}
