package com.app.quizz.service;

import com.app.quizz.model.Question;
import com.app.quizz.model.QuizSession;
import com.app.quizz.model.UserAnswer;
import com.app.quizz.repository.QuestionRepository;
import com.app.quizz.repository.QuizSessionRepository;
import com.app.quizz.repository.UserAnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class QuizService {

    @Autowired
    private QuizSessionRepository repo;

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private UserAnswerRepository userAnswerRepo;

    // ✅ Start Quiz
    public QuizSession startQuiz(Integer userId) {

        QuizSession session = new QuizSession();

        // set user id
        session.setUserId(userId);

        // set current time
        session.setStartTime(LocalDateTime.now());

        // save in DB
        return repo.save(session);
    }

    public UserAnswer submitAnswer(Integer sessionId, Integer questionId, String selectedAnswer) {

        // Step 1: Get question from DB
        Question question = questionRepo.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        // Step 2: Check correct answer
        boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(selectedAnswer);

        // Step 3: Save answer
        UserAnswer answer = new UserAnswer();
        answer.setSessionId(sessionId);
        answer.setQuestionId(questionId);
        answer.setSelectedAnswer(selectedAnswer);
        answer.setIsCorrect(isCorrect);

        return userAnswerRepo.save(answer);
    }

    public Map<String, Integer> getResult(Integer sessionId) {

        Integer total = userAnswerRepo.countTotalQuestions(sessionId);
        Integer correct = userAnswerRepo.countCorrectAnswers(sessionId);

        Integer incorrect = total - correct;

        Map<String, Integer> result = new HashMap<>();
        result.put("total", total);
        result.put("correct", correct);
        result.put("incorrect", incorrect);

        return result;
    }
}