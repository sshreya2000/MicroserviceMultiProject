package com.example.quizservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
//    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /*
    @FeignClient(name = "question-service")
    public interface QuestionClient {
        @GetMapping("/api/questions")
        List<Question> getAllQuestions();
    }
    */
}
