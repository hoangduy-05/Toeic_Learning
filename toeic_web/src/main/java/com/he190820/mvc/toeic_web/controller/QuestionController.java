package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.question.QuestionCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.question.QuestionUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/questions")
@CrossOrigin("*")
public class QuestionController {
    private final QuestionService questionService;

    @PostMapping("/create")
    public ApiResponse<QuestionResponse> createQuestion(@RequestBody QuestionCreateRequest request){
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        QuestionResponse responseQuestion = questionService.createQuestion(request);
        response.setMessage("Question created successfully");
        response.setResult(responseQuestion);
        return  response;
    }

    @PatchMapping("/update/{id}")
    public ApiResponse<QuestionResponse> updateQuestion(@PathVariable("id") Long id,@RequestBody QuestionUpdateRequest request){
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        QuestionResponse responseQuestion = questionService.updateQuestion(id, request);
        response.setMessage("Question updated successfully");
        response.setResult(responseQuestion);
        return response;
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<QuestionResponse> deleteQuestion(@PathVariable("id") Long id){
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        QuestionResponse responseQuestion = questionService.deleteQuestion(id);
        response.setMessage("Question deleted successfully");
        response.setResult(responseQuestion);
        return response;
    }





}
