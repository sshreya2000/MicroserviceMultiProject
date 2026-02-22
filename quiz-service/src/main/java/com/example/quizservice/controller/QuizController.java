package com.example.quizservice.controller;

import com.example.common.dto.ApiResponse;
import com.example.quizservice.dto.Question;
import com.example.quizservice.entity.Quiz;
import com.example.quizservice.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.findAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody Quiz quiz) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.save(quiz)));
    }

    @GetMapping("/questions")
    public ResponseEntity<ApiResponse> getAllQuestions() {
        return ResponseEntity.ok(ApiResponse.success(service.getAllQuestions()));
    }
}
