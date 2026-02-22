package com.example.questionservice.service.Impl;

import com.example.questionservice.entity.Question;
import com.example.questionservice.repository.QuestionRepository;
import com.example.questionservice.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository repository;

    public QuestionServiceImpl(QuestionRepository repository) {
        this.repository = repository;
    }

    public List<Question> findAll() {
        return repository.findAll();
    }

    public Question save(Question question) {
        return repository.save(question);
    }
}
