package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.question.QuestionCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.question.QuestionUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.model.Question;

import java.util.List;

public interface QuestionService {

    QuestionResponse createQuestion(QuestionCreateRequest request);

    QuestionResponse updateQuestion(Long id, QuestionUpdateRequest request);
    QuestionResponse deleteQuestion(Long questionId);

    List<QuestionResponse> getAllQuestionsByTest(Long testId);
    Question getQuestionById(Long id);




}