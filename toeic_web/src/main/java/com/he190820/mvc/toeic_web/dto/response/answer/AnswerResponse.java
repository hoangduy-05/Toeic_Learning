package com.he190820.mvc.toeic_web.dto.response.answer;

import com.he190820.mvc.toeic_web.enums.TestStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnswerResponse {

    private Long id;

    private String content;

    private Boolean isCorrect;



}