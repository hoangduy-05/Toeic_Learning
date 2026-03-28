package com.he190820.mvc.toeic_web.dto.response.testattempt;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestSubmitResponse {
    private Long attemptId;

    private Integer listeningScore;
    private Integer readingScore;
    private Integer totalScore;

    private Integer totalCorrect;
    private Integer totalIncorrect;
    private Integer totalSkipped;
}
