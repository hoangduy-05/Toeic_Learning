package com.he190820.mvc.toeic_web.mapper.impl;

import com.he190820.mvc.toeic_web.dto.request.test.TestCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import com.he190820.mvc.toeic_web.mapper.TestMapper;
import com.he190820.mvc.toeic_web.model.Test;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class TestMapperImpl implements TestMapper {
    @Override
    public Test toTestEntity(TestCreateRequest request) {
        if(request == null) {
            return null;
        }
        Test testEntity = new Test();
        testEntity.setTitle(request.getTitle());
        testEntity.setDescription(request.getDescription());
        testEntity.setTotalQuestions(request.getTotalQuestions());
        testEntity.setDurationMinutes(request.getDurationMinutes());
        return testEntity;
    }

    @Override
    public TestResponse toTestResponse(Test test) {
        if(test == null) {
            return null;
        }
        TestResponse testResponse = new TestResponse();
        testResponse.setId(test.getId());
        testResponse.setTitle(test.getTitle());
        testResponse.setDescription(test.getDescription());
        testResponse.setTotalQuestions(test.getTotalQuestions());
        testResponse.setDurationMinutes(test.getDurationMinutes());
        testResponse.setCreatedAt(LocalDateTime.now());
        return testResponse;
    }


}
