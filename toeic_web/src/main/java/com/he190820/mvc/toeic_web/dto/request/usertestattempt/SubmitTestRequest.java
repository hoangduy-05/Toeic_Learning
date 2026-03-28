package com.he190820.mvc.toeic_web.dto.request.usertestattempt;

import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubmitTestRequest {
    private Long testAttemptId;

    private LocalDateTime submitTime;

    private AnswerSubmitionRequest userAnswers;
}
