package com.question.QuestionService.repositories;

import com.question.QuestionService.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    public List<Question> findByQuizId(Long id);
}
