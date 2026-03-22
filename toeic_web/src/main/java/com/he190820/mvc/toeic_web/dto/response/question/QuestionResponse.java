package com.he190820.mvc.toeic_web.dto.response.question;

import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponse {

    private Long id;

    private Long testId;

    private Long partId;

    private Long categoryId;

    private Integer questionNumber;

    private String content;

    private String audioUrl;

    private String imageUrl;

    private String explanation;

    private List<AnswerResponse> answers;

}