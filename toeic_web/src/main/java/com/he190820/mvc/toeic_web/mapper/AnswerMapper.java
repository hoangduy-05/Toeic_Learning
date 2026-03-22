package com.he190820.mvc.toeic_web.mapper;

import com.he190820.mvc.toeic_web.dto.request.answer.AnswerCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import com.he190820.mvc.toeic_web.model.Answer;

public interface AnswerMapper {
    Answer toAnswerEntity(AnswerCreateRequest request);
    AnswerResponse toAnswerResponse(Answer answer);
}