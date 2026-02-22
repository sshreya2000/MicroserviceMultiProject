package com.example.quizservice.service;

import com.example.common.dto.ApiResponse;
import com.example.quizservice.client.QuestionClient;
import com.example.quizservice.dto.Question;
import com.example.quizservice.entity.Quiz;
import com.example.quizservice.repository.QuizRepository;
import org.springframework.stereotype.Service;
// import org.springframework.web.client.RestTemplate;

import java.util.List;

public interface QuizService {
    public List<Quiz> findAll();

    public Quiz save(Quiz quiz);

    public List<Question> getAllQuestions();
}
