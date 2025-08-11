package com.quiz.QuizService.services.impl;

import com.quiz.QuizService.entity.Quiz;

import com.quiz.QuizService.repositories.QuizRepository;
import com.quiz.QuizService.services.QuestionClient;
import com.quiz.QuizService.services.QuizServices;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServicesImpl implements QuizServices {

    private final QuizRepository quizRepository;
    private final QuestionClient questionClient;

    public QuizServicesImpl(QuizRepository quizRepository, QuestionClient questionClient) {
        this.quizRepository = quizRepository;
        this.questionClient = questionClient;
    }

    @Override
    public Quiz add(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public List<Quiz> getAllQuiz() {
        return quizRepository.findAll()
                .stream()
                .map(quiz -> {
                    quiz.setQuestions(questionClient.getQuestions(quiz.getId()));
                    return quiz;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Quiz getQuizById(Long id) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(()->new RuntimeException("Quiz not found"));
        quiz.setQuestions(questionClient.getQuestions(id));
        return quiz;
    }
}
