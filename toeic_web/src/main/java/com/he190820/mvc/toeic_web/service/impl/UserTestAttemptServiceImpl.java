package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.usertestattempt.StartTestRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestStartResponse;
import com.he190820.mvc.toeic_web.mapper.TestMapper;
import com.he190820.mvc.toeic_web.model.Test;
import com.he190820.mvc.toeic_web.model.UserTestAttempt;
import com.he190820.mvc.toeic_web.repository.TestRepository;
import com.he190820.mvc.toeic_web.repository.UserTestAttemptRepository;
import com.he190820.mvc.toeic_web.service.QuestionService;
import com.he190820.mvc.toeic_web.service.TestService;
import com.he190820.mvc.toeic_web.service.UserService;
import com.he190820.mvc.toeic_web.service.UserTestAttemptService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserTestAttemptServiceImpl implements UserTestAttemptService {
    private final UserTestAttemptRepository userTestAttemptRepository;
    private final TestService testService;
    private final UserService userService;
    private final QuestionService questionService;
    public UserTestAttemptServiceImpl(UserTestAttemptRepository userTestAttemptRepository, TestMapper testMapper, TestService testService, UserService userService, QuestionService questionService) {
        this.userTestAttemptRepository = userTestAttemptRepository;
        this.testService = testService;
        this.userService = userService;
        this.questionService = questionService;
    }

    @Override
    public TestStartResponse startTestAttempt(StartTestRequest request) {
        UserTestAttempt userTestAttempt = new UserTestAttempt();
        Test test = new Test();
        test = testService.getTestById(request.getTestId());
        List<QuestionResponse> questions = new ArrayList<>();
        userTestAttempt.setTest(test);
        userTestAttempt.setUser(userService.getUserById(request.getUserId()));
        userTestAttempt.setStartTime(LocalDateTime.now());
        UserTestAttempt savedAttempt = userTestAttemptRepository.save(userTestAttempt);
        TestStartResponse testStartResponse = new TestStartResponse();
        testStartResponse.setTest(testService.findById(request.getTestId()));
        questions = questionService.getAllQuestionsByTest(request.getTestId());
        testStartResponse.setQuestions(questions);
        testStartResponse.setStartTime(LocalDateTime.now());
        testStartResponse.setAttemptId(savedAttempt.getId());
        return testStartResponse;
    }
}
