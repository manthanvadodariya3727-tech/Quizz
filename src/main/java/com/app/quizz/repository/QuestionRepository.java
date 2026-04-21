package com.app.quizz.repository;

import com.app.quizz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    @Query(value = "SELECT * FROM question WHERE id NOT IN (:ids) ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Question findRandomQuestionExcluding(List<Integer> ids);
}