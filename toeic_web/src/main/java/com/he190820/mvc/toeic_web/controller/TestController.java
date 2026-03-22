package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.test.TestCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.test.TestUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import com.he190820.mvc.toeic_web.service.TestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tests")
@CrossOrigin("*")
public class TestController {
    private final TestService testService;

    @PostMapping("/create")
    public ApiResponse<TestResponse>createTest(@RequestBody @Valid TestCreateRequest testCreateRequest){
        ApiResponse<TestResponse> apiResponse = new ApiResponse<>();
        testService.createTest(testCreateRequest);
        return apiResponse;
    }

    @PatchMapping("/update/{id}")
    public ApiResponse<TestResponse> updateTest(@PathVariable("id") Long id, @RequestBody TestUpdateRequest testUpdateRequest) {
        ApiResponse<TestResponse> response = new ApiResponse<>();
        TestResponse userResponse = testService.updateTest(id, testUpdateRequest);
        response.setMessage("Update user successfully");
        response.setResult(userResponse);
        return response;
    }

    @GetMapping("/getAll")
    public ApiResponse<List<TestResponse>> getAllTest(){
        ApiResponse<List<TestResponse>> response = new ApiResponse<>();
        response.setResult(testService.findAll());
        response.setMessage("Get all test successfully");
        return response;
    }
    @DeleteMapping("/delete/{id}")
    public ApiResponse<TestResponse> deleteTest(@PathVariable("id") long id) {
        ApiResponse<TestResponse> response = new ApiResponse<>();
        TestResponse testResponse = testService.deleteTest(id);
        response.setMessage("Delete user successfully");
        response.setResult(testResponse);
        return response;
    }

}
