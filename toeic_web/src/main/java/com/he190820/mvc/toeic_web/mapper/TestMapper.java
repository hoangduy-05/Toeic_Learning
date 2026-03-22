package com.he190820.mvc.toeic_web.mapper;

import com.he190820.mvc.toeic_web.dto.request.test.TestCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.test.TestResponse;
import com.he190820.mvc.toeic_web.model.Test;

public interface TestMapper {
    Test toTestEntity(TestCreateRequest request);
    TestResponse toTestResponse(Test test);
}
