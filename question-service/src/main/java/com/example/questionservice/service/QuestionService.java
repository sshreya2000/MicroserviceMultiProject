package com.example.questionservice.service;

import com.example.questionservice.entity.Question;
import com.example.questionservice.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface QuestionService {
    public List<Question> findAll();

    public Question save(Question question);
}
