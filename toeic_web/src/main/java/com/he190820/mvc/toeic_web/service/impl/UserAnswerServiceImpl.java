package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.useranswer.AnswerSubmitionRequest;
import com.he190820.mvc.toeic_web.dto.response.useranswer.UserAnswerResponse;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.mapper.AnswerMapper;
import com.he190820.mvc.toeic_web.mapper.QuestionMapper;
import com.he190820.mvc.toeic_web.model.Answer;
import com.he190820.mvc.toeic_web.model.Question;
import com.he190820.mvc.toeic_web.model.UserAnswer;
import com.he190820.mvc.toeic_web.model.UserTestAttempt;
import com.he190820.mvc.toeic_web.repository.UserAnswerRepository;
import com.he190820.mvc.toeic_web.service.AnswerService;
import com.he190820.mvc.toeic_web.service.QuestionService;
import com.he190820.mvc.toeic_web.service.UserAnswerService;
import com.he190820.mvc.toeic_web.service.UserTestAttemptService;
import org.springframework.stereotype.Service;

@Service
public class UserAnswerServiceImpl implements UserAnswerService {
    private final UserAnswerRepository userAnswerRepository;
    private final AnswerService answerService;
    private final UserTestAttemptService userTestAttemptService;
    private final QuestionService questionService;
    private final AnswerMapper answerMapper;
    private final QuestionMapper questionMapper;
    public UserAnswerServiceImpl(UserAnswerRepository userAnswerRepository, AnswerService answerService, UserTestAttemptService userTestAttemptService, QuestionService questionService, AnswerMapper answerMapper, QuestionMapper questionMapper) {
        this.userAnswerRepository = userAnswerRepository;
        this.answerService = answerService;
        this.userTestAttemptService = userTestAttemptService;
        this.questionService = questionService;
        this.answerMapper = answerMapper;
        this.questionMapper = questionMapper;
    }

    @Override
    public UserAnswerResponse selectAnswer(AnswerSubmitionRequest request) {
        UserAnswer userAnswer = new UserAnswer();
        Answer answer = answerService.findAnswer(request.getSelectedAnswerId());
        Question question = questionService.getQuestionById(request.getQuestionId());
        UserTestAttempt userTestAttempt= userTestAttemptService.getUserTestAttemptById(request.getTestAttemptId());
        if(userTestAttempt.getTest().getId() != question.getTest().getId()){
            throw new AppException(ErrorCode.QUESTION_NOT_BELONG);
        }
        userAnswer.setSelectedAnswer(answer);
        userAnswer.setAttempt(userTestAttemptService.getUserTestAttemptById(request.getTestAttemptId()));
        userAnswer.setQuestion(question);
        userAnswer.setIsCorrect(answer.getIsCorrect());
        UserAnswer userAnswerResponse = userAnswerRepository.save(userAnswer);
        UserAnswerResponse answerResponse = new UserAnswerResponse();
        answerResponse.setSelectedAnswer(answerMapper.toAnswerResponse(answer));
        answerResponse.setIsCorrect(answer.getIsCorrect());
        answerResponse.setQuestion(questionMapper.toQuestionResponse(question));
        answerResponse.setId(userAnswerResponse.getId());
        answerResponse.setAttemptId(userAnswerResponse.getAttempt().getId());
        return answerResponse;
    }
}
