package com.he190820.mvc.toeic_web.dto.request.usertestattempt;

import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;


import java.time.LocalDateTime;
import java.util.List;

public class SubmitTestRequest {

    private Long testAttemptId;

    private LocalDateTime submitTime;

    private List<AnswerSubmitionRequest> userAnswers;

}
