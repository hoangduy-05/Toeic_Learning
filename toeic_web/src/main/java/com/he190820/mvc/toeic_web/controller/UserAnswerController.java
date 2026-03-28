package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;
import com.he190820.mvc.toeic_web.dto.response.useranswer.UserAnswerResponse;
import com.he190820.mvc.toeic_web.service.UserAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/useranswer")
@CrossOrigin("*")
public class UserAnswerController {
    private final UserAnswerService userAnswerService;

    @PostMapping("/select")
    public ApiResponse<UserAnswerResponse> selectAnswer(@RequestBody AnswerSubmitionRequest answerSubmitionRequest) {
        ApiResponse<UserAnswerResponse> apiResponse = new ApiResponse<>();
        UserAnswerResponse userAnswerResponse = userAnswerService.selectAnswer(answerSubmitionRequest);
        apiResponse.setResult(userAnswerResponse);
        apiResponse.setMessage("success");
        return apiResponse;
    }


}
