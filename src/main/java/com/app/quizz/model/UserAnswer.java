package com.app.quizz.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer sessionId;
    private Integer questionId;

    private String selectedAnswer;

    private Boolean isCorrect;
}