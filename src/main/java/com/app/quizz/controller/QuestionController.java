package com.app.quizz.controller;

import com.app.quizz.dto.QuestionDTO;
import com.app.quizz.model.Question;
import com.app.quizz.service.QuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService service;


    @PostMapping("/add")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        return ResponseEntity.ok(service.addQuestion(question));
    }

    @PostMapping("/addAll")
    public ResponseEntity<List<Question>> addAllQuestions(@RequestBody List<Question> questions) {
        return ResponseEntity.ok(service.addAllQuestions(questions));
    }

    @GetMapping("/get")
    public QuestionDTO getQuestion(@RequestParam Integer sessionId) {
        return service.getRandomQuestion(sessionId);
    }
}
