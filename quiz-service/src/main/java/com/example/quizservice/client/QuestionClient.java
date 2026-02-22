package com.example.quizservice.client;

import com.example.common.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "question-service")
public interface QuestionClient {
    @GetMapping("/api/questions")
    ResponseEntity<ApiResponse> getAll();
}
