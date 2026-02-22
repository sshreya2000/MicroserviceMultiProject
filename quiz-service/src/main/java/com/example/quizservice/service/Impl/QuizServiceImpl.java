package com.example.quizservice.service.Impl;

import com.example.common.dto.ApiResponse;
import com.example.quizservice.client.QuestionClient;
import com.example.quizservice.dto.Question;
import com.example.quizservice.entity.Quiz;
import com.example.quizservice.repository.QuizRepository;
import com.example.quizservice.service.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {
    private final QuizRepository repository;
    private final QuestionClient questionClient;
    // private final RestTemplate restTemplate;

    public QuizService(QuizRepository repository, QuestionClient questionClient) {
        this.repository = repository;
        this.questionClient = questionClient;
        // this.restTemplate = restTemplate;
    }

    public List<Quiz> findAll() {
        return repository.findAll();
    }

    public Quiz save(Quiz quiz) {
        return repository.save(quiz);
    }

    public List<Question> getAllQuestions() {
        ApiResponse response = questionClient.getAll().getBody();
        return response != null ? (List<Question>) response.getData() : List.of();


        /*
        ApiResponse response = restTemplate.getForObject(
                "http://question-service/api/questions",
                ApiResponse.class
        );
        return response != null ? (List<Question>) response.getData() : List.of();
        */
    }
}
