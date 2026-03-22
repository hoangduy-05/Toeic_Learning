package com.he190820.mvc.toeic_web.dto.request.question;

import com.he190820.mvc.toeic_web.dto.request.answer.AnswerCreateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class QuestionCreateRequest {

    @NotNull(message = "TESTID_NOT_NULL")
    private Long testId;

    @NotNull(message = "PARTID_NOT_NULL")
    private Long partId;

    @NotNull(message = "CATEGORY_NOT_NULL")
    private Long categoryId;

    @NotNull(message = "QUESTION_NUMBER_NOT_NULL")
    @Min(value = 1, message = "QUESTION_NUMBER_MUST_BE_GREATER_THAN_0")
    private Integer questionNumber;

    @NotBlank(message = "CONTENT_NOT_BLANK")
    private String content;

    private String audioUrl;

    private String imageUrl;

    private String explanation;

    @NotEmpty(message = "ANSWERS_NOT_EMPTY")
    @Valid
    private List<AnswerCreateRequest> answers;
}