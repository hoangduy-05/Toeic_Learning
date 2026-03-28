package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import com.he190820.mvc.toeic_web.mapper.AnswerMapper;
import com.he190820.mvc.toeic_web.model.Answer;
import com.he190820.mvc.toeic_web.repository.AnswerRepository;
import com.he190820.mvc.toeic_web.repository.UserAnswerRepository;
import com.he190820.mvc.toeic_web.service.AnswerService;
import org.springframework.stereotype.Service;

@Service
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;
    private final AnswerMapper answerMapper;
    public AnswerServiceImpl(AnswerRepository answerRepository, AnswerMapper answerMapper) {
        this.answerRepository = answerRepository;
        this.answerMapper = answerMapper;
    }

    @Override
    public AnswerResponse getAnswerById(Long id) {

        return answerMapper.toAnswerResponse(answerRepository.findById(id).get());
    }

    @Override
    public Answer findAnswer(Long id) {
        return answerRepository.findById(id).get();
    }
}
