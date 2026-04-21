package com.app.quizz.dto;

import lombok.Data;

@Data
public class QuestionDTO {

    private Integer id;
    private String questionTitle;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
}