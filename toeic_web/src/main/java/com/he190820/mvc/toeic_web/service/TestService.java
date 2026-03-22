package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.test.TestCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.test.TestUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import com.he190820.mvc.toeic_web.model.Test;

import java.util.List;

public interface TestService {
    TestResponse createTest(TestCreateRequest test);
    TestResponse updateTest(Long id,TestUpdateRequest test);
    List<TestResponse> findAll();
    TestResponse deleteTest(Long id);
    TestResponse findById(Long id);
    Test getTestById(Long id);
}
