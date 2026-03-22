package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.test.TestCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.test.TestUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.mapper.TestMapper;
import com.he190820.mvc.toeic_web.model.Test;
import com.he190820.mvc.toeic_web.repository.TestRepository;
import com.he190820.mvc.toeic_web.service.TestService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TestServiceImpl implements TestService {
    private final TestRepository testRepository;
    private final TestMapper mapper;

    public TestServiceImpl(TestRepository testRepository, TestMapper mapper) {
        this.testRepository = testRepository;
        this.mapper = mapper;
    }

    @Override
    public TestResponse createTest(TestCreateRequest testRequest) {
        try {
            Test test = mapper.toTestEntity(testRequest);
            test.setCreatedAt(LocalDateTime.now());
            Test savedTest = testRepository.save(test);
            return mapper.toTestResponse(savedTest);
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppException(ErrorCode.CREATE_TEST_FAILED);
        }
    }

    @Override
    public TestResponse updateTest(Long id,TestUpdateRequest test) {
        Test updatedTest = testRepository.findById(id).
                orElseThrow(() -> new AppException(ErrorCode.TEST_NOT_FOUND));
        updatedTest.setTitle(test.getTitle());
        updatedTest.setDescription(test.getDescription());
        updatedTest.setTotalQuestions(test.getTotalQuestions());
        updatedTest.setDurationMinutes(test.getDurationMinutes());
        updatedTest.setCreatedAt(LocalDateTime.now());
        testRepository.save(updatedTest);
        return mapper.toTestResponse(updatedTest);
    }

    @Override
    public List<TestResponse> findAll() {
        return testRepository.findAll().stream().map(mapper::toTestResponse).collect(Collectors.toList());
    }

    @Override
    public TestResponse deleteTest(Long id) {
        Test test = testRepository.findById(id).
                orElseThrow(() -> new AppException(ErrorCode.TEST_NOT_FOUND));
        TestResponse response = mapper.toTestResponse(test);
        testRepository.delete(test);
        return response;
    }

    @Override
    public TestResponse findById(Long id) {
        return testRepository.findById(id).map(mapper::toTestResponse).orElseThrow(() -> new AppException(ErrorCode.TEST_NOT_FOUND));
    }

    @Override
    public Test getTestById(Long id) {
        return testRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.TEST_NOT_FOUND));
    }
}
