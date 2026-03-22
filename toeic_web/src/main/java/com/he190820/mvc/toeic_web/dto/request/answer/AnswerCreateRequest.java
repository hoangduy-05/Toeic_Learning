package com.he190820.mvc.toeic_web.dto.request.answer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AnswerCreateRequest {

    @NotBlank(message = "ANSWER_CONTENT_NOT_BLANK")
    private String content;

    @NotNull(message = "IS_CORRECT_NOT_NULL")
    private Boolean isCorrect;
}