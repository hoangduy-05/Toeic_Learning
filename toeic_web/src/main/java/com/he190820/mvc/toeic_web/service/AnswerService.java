package com.he190820.mvc.toeic_web.service;


import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;
import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import com.he190820.mvc.toeic_web.model.Answer;

public interface AnswerService {
    AnswerResponse getAnswerById(Long id);
    Answer findAnswer(Long id);

}
