package com.he190820.mvc.toeic_web.mapper;

import com.he190820.mvc.toeic_web.dto.request.question.QuestionCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.model.Question;

public interface QuestionMapper {
    Question toQuestionEntity(QuestionCreateRequest request);
    QuestionResponse toQuestionResponse(Question question);
}
