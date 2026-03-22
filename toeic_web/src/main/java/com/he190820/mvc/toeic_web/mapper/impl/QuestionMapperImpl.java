package com.he190820.mvc.toeic_web.mapper.impl;

import com.he190820.mvc.toeic_web.dto.request.question.QuestionCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.mapper.AnswerMapper;
import com.he190820.mvc.toeic_web.mapper.QuestionMapper;
import com.he190820.mvc.toeic_web.model.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class QuestionMapperImpl implements QuestionMapper {

    private final AnswerMapper answerMapper;

    @Override
    public Question toQuestionEntity(QuestionCreateRequest request) {
        if (request == null) {
            return null;
        }

        Question question = new Question();
        question.setQuestionNumber(request.getQuestionNumber());
        question.setContent(request.getContent());
        question.setAudioUrl(request.getAudioUrl());
        question.setImageUrl(request.getImageUrl());
        question.setExplanation(request.getExplanation());

        if (request.getAnswers() != null) {
            request.getAnswers().forEach(ansReq -> {
                question.addAnswer(answerMapper.toAnswerEntity(ansReq));
            });
        }

        return question;
    }

    @Override
    public QuestionResponse toQuestionResponse(Question question) {
        if (question == null) {
            return null;
        }

        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setQuestionNumber(question.getQuestionNumber());
        response.setContent(question.getContent());
        response.setAudioUrl(question.getAudioUrl());
        response.setImageUrl(question.getImageUrl());
        response.setExplanation(question.getExplanation());

        if (question.getTest() != null) {
            response.setTestId(question.getTest().getId());
        }
        if (question.getPart() != null) {
            response.setPartId(question.getPart().getId());
        }
        if (question.getCategory() != null) {
            response.setCategoryId(question.getCategory().getId());
        }

        if (question.getAnswers() != null) {
            List<AnswerResponse> answerResponses = question.getAnswers().stream()
                    .map(answerMapper::toAnswerResponse)
                    .collect(Collectors.toList());

            response.setAnswers(answerResponses);
        }

        return response;
    }
}