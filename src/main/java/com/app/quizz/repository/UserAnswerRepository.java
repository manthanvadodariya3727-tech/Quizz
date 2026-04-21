package com.app.quizz.repository;

import com.app.quizz.model.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserAnswerRepository extends JpaRepository<UserAnswer, Integer> {

    @Query("SELECT ua.questionId FROM UserAnswer ua WHERE ua.sessionId = :sessionId")
    List<Integer> findAnsweredQuestionIds(Integer sessionId);

    @Query("SELECT COUNT(ua) FROM UserAnswer ua WHERE ua.sessionId = :sessionId")
    Integer countTotalQuestions(Integer sessionId);

    @Query("SELECT COUNT(ua) FROM UserAnswer ua WHERE ua.sessionId = :sessionId AND ua.isCorrect = true")
    Integer countCorrectAnswers(Integer sessionId);
}