package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;
import com.he190820.mvc.toeic_web.dto.response.useranswer.UserAnswerResponse;

public interface UserAnswerService {
    UserAnswerResponse selectAnswer(AnswerSubmitionRequest request);
}
