package com.question.QuestionService.services;



import com.question.QuestionService.entity.Question;

import java.util.List;

public interface QuestionServices {
    public Question add(Question question);

    public List<Question> getAllQuestions();

    public List<Question> getQuestionByQuizId(Long id);
}
