package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.usertestattempt.StartTestRequest;
import com.he190820.mvc.toeic_web.dto.request.usertestattempt.SubmitTestRequest;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestStartResponse;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestSubmitResponse;
import com.he190820.mvc.toeic_web.model.UserTestAttempt;

import java.util.List;

public interface UserTestAttemptService {
    public TestStartResponse startTestAttempt(StartTestRequest request);
    public UserTestAttempt getUserTestAttemptById(Long id);
    public TestSubmitResponse submitTestAttempt(List<SubmitTestRequest> request);
}
