package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.usertestattempt.StartTestRequest;
import com.he190820.mvc.toeic_web.dto.request.usertestattempt.SubmitTestRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestStartResponse;
import com.he190820.mvc.toeic_web.dto.response.testattempt.TestSubmitResponse;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.mapper.TestMapper;
import com.he190820.mvc.toeic_web.model.*;
import com.he190820.mvc.toeic_web.repository.UserTestAttemptRepository;
import com.he190820.mvc.toeic_web.service.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserTestAttemptServiceImpl implements UserTestAttemptService {
    private final UserTestAttemptRepository userTestAttemptRepository;
    private final TestService testService;
    private final UserService userService;
    private final QuestionService questionService;
    private final AnswerService answerService;

    public UserTestAttemptServiceImpl(UserTestAttemptRepository userTestAttemptRepository, TestMapper testMapper, TestService testService, UserService userService, QuestionService questionService, AnswerService answerService) {
        this.userTestAttemptRepository = userTestAttemptRepository;
        this.testService = testService;
        this.userService = userService;
        this.questionService = questionService;
        this.answerService = answerService;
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

    @Override
    public UserTestAttempt getUserTestAttemptById(Long id) {
        return userTestAttemptRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TestSubmitResponse submitTestAttempt(List<SubmitTestRequest> request) {
        if (request == null || request.isEmpty()) {
            throw new IllegalArgumentException("Dữ liệu nộp bài không được để trống");
        }

        TestSubmitResponse testSubmitResponse = new TestSubmitResponse();
        List<UserAnswer> newAnswers = new ArrayList<>();

        UserTestAttempt userTestAttempt = getUserTestAttemptById(request.get(0).getTestAttemptId());

        for (SubmitTestRequest submitTestRequest : request) {
            UserAnswer userAnswer = new UserAnswer();
            Question question = questionService.getQuestionById(submitTestRequest.getUserAnswers().getQuestionId());
            Answer selectAnswer = answerService.findAnswer(submitTestRequest.getUserAnswers().getSelectedAnswerId());
            if(selectAnswer.getQuestion().getId() != question.getId()){
                throw new AppException(ErrorCode.ANSWER_NOT_BELONG_QUESTIOn);
            }
            userAnswer.setAttempt(userTestAttempt);
            userAnswer.setQuestion(question);
            userAnswer.setSelectedAnswer(selectAnswer);
            boolean isCorrect = selectAnswer != null && Boolean.TRUE.equals(selectAnswer.getIsCorrect());
            userAnswer.setIsCorrect(isCorrect);
            newAnswers.add(userAnswer);
        }

        if (userTestAttempt.getUserAnswers() != null) {
            userTestAttempt.getUserAnswers().clear();
            userTestAttempt.getUserAnswers().addAll(newAnswers);
        } else {
            userTestAttempt.setUserAnswers(newAnswers);
        }

        userTestAttempt.setSubmitTime(LocalDateTime.now());

        int listeningScore = getScore(newAnswers, "listening");
        int readingScore = getScore(newAnswers, "reading");
        int totalScore = listeningScore + readingScore;
        int totalSkipped = countSkipped(newAnswers);

        int totalIncorrect = userTestAttempt.getTest().getTotalQuestions() - totalScore - totalSkipped;

        userTestAttempt.setListeningScore(listeningScore);
        userTestAttempt.setReadingScore(readingScore);
        userTestAttempt.setTotalScore(totalScore);

        userTestAttemptRepository.save(userTestAttempt);

        testSubmitResponse.setAttemptId(userTestAttempt.getId());
        testSubmitResponse.setListeningScore(listeningScore);
        testSubmitResponse.setReadingScore(readingScore);
        testSubmitResponse.setTotalScore(totalScore);
        testSubmitResponse.setTotalIncorrect(totalIncorrect);
        testSubmitResponse.setTotalSkipped(totalSkipped);

        return testSubmitResponse;
    }

    public int countSkipped(List<UserAnswer> userAnswers) {
        return (int) userAnswers.stream()
                .filter(ua -> ua.getSelectedAnswer() == null)
                .count();
    }

    public int getScore(List<UserAnswer> userAnswers, String type) {
        int score = 0;
        List<Integer> listeningParts = List.of(1, 2, 3, 4);
        List<Integer> readingParts = List.of(5, 6, 7);

        for (UserAnswer userAnswer : userAnswers) {
            if (Boolean.TRUE.equals(userAnswer.getIsCorrect())) {
                int partNumber = userAnswer.getQuestion().getPart().getPartNumber();
                if ("listening".equals(type) && listeningParts.contains(partNumber)) {
                    score++;
                } else if ("reading".equals(type) && readingParts.contains(partNumber)) {
                    score++;
                }
            }
        }
        return score;
    }
}