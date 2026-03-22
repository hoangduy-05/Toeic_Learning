package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.usertestattempt.StartTestRequest;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestStartResponse;

public interface UserTestAttemptService {
    public TestStartResponse startTestAttempt(StartTestRequest request);
}
