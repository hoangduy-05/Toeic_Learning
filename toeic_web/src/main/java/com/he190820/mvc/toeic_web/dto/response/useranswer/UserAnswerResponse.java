package com.he190820.mvc.toeic_web.dto.response.useranswer;

import com.he190820.mvc.toeic_web.model.Answer;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAnswerResponse {

    private Long id;

    private Long attemptId;


    private Long questionId;

    private Answer selectedAnswer;

    private Boolean isCorrect;
}
