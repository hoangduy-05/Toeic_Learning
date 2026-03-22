package com.he190820.mvc.toeic_web.dto.response.testattempt;

import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestStartResponse {
    private Long attemptId;
    private LocalDateTime startTime;
    private List<QuestionResponse> questions;
    private TestResponse test;
}
