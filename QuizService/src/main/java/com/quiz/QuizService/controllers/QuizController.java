package com.quiz.QuizService.controllers;


import com.quiz.QuizService.entity.Quiz;
import com.quiz.QuizService.services.QuizServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizServices quizServices;

    public QuizController(QuizServices quizServices) {
        this.quizServices = quizServices;
    }

    @PostMapping
    public Quiz addQuiz(@RequestBody Quiz quiz){
        try{
            return quizServices.add(quiz);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public List<Quiz> getAll(){
        try {
            return quizServices.getAllQuiz();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public Quiz getQuizById(@PathVariable Long id){
        try {
            return quizServices.getQuizById(id);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
