package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.usertestattempt.StartTestRequest;
import com.he190820.mvc.toeic_web.dto.request.usertestattempt.SubmitTestRequest;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestStartResponse;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestSubmitResponse;
import com.he190820.mvc.toeic_web.service.UserTestAttemptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/attempt")
@CrossOrigin("*")
public class UserAttemptController {

    private final UserTestAttemptService userTestAttemptService;

    @PostMapping("/start")
    public ApiResponse<TestStartResponse> startTest(@RequestBody StartTestRequest startTestRequest) {
        ApiResponse<TestStartResponse> apiResponse = new ApiResponse<>();
        TestStartResponse testStartResponse = userTestAttemptService.startTestAttempt(startTestRequest);
        apiResponse.setResult(testStartResponse);
        return apiResponse;
    }

    @PostMapping("/submit")
    public ApiResponse<TestSubmitResponse>  submitTest(@RequestBody List<SubmitTestRequest> submitTestRequest) {
        ApiResponse<TestSubmitResponse> apiResponse = new ApiResponse<>();
        TestSubmitResponse testSubmitResponse = userTestAttemptService.submitTestAttempt(submitTestRequest);
        apiResponse.setResult(testSubmitResponse);
        apiResponse.setMessage("Submit test attempt successfully");
        return apiResponse;
    }


}