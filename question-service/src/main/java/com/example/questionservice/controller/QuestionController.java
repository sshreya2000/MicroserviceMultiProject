package com.example.questionservice.controller;

import com.example.common.dto.ApiResponse;
import com.example.questionservice.entity.Question;
import com.example.questionservice.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.findAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody Question question) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.save(question)));
    }
}
