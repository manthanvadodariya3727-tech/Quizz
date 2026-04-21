package com.app.quizz.controller;

import com.app.quizz.model.QuizSession;
import com.app.quizz.model.UserAnswer;
import com.app.quizz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService service;

    // ✅ Start Quiz API
    @PostMapping("/start")
    public QuizSession startQuiz(@RequestParam Integer userId) {
        return service.startQuiz(userId);
    }

    @PostMapping("/answer")
    public UserAnswer submitAnswer(
            @RequestParam Integer sessionId,
            @RequestParam Integer questionId,
            @RequestParam String selectedAnswer
    ) {
        return service.submitAnswer(sessionId, questionId, selectedAnswer);
    }

    @GetMapping("/result")
    public Map<String, Integer> getResult(@RequestParam Integer sessionId) {
        return service.getResult(sessionId);
    }
}