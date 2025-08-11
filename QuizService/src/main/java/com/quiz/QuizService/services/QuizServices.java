package com.quiz.QuizService.services;

import com.quiz.QuizService.entity.Quiz;

import java.util.List;

public interface QuizServices {
    public Quiz add(Quiz quiz);

    public List<Quiz> getAllQuiz();

    public Quiz getQuizById(Long id);
}
