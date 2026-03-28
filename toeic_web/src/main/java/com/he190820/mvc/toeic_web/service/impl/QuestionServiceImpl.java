package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.answer.AnswerUpdateRequest;
import com.he190820.mvc.toeic_web.dto.request.question.QuestionCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.question.QuestionUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.question.QuestionResponse;
import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.mapper.QuestionMapper;
import com.he190820.mvc.toeic_web.model.*;
import com.he190820.mvc.toeic_web.repository.PartRepository;
import com.he190820.mvc.toeic_web.repository.QuestionCategoryRepository;
import com.he190820.mvc.toeic_web.repository.QuestionRepository;
import com.he190820.mvc.toeic_web.repository.TestRepository;
import com.he190820.mvc.toeic_web.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final TestRepository testRepository;
    private final PartRepository partRepository;
    private final QuestionCategoryRepository categoryRepository;
    private final QuestionMapper questionMapper;

    @Override
    @Transactional
    public QuestionResponse createQuestion(QuestionCreateRequest request) {
        // 1. Validate các khóa ngoại có tồn tại không
        Test test = testRepository.findById(request.getTestId())
                .orElseThrow(() -> new AppException(ErrorCode.TEST_NOT_FOUND));

        Part part = partRepository.findById(request.getPartId())
                .orElseThrow(() -> new AppException(ErrorCode.PART_NOT_FOUND));

        QuestionCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        Question question = questionMapper.toQuestionEntity(request);

        question.setTest(test);
        question.setPart(part);
        question.setCategory(category);

        Question savedQuestion = questionRepository.save(question);

        return questionMapper.toQuestionResponse(savedQuestion);
    }

    @Override
    @Transactional
    public QuestionResponse updateQuestion(Long id, QuestionUpdateRequest request) {
        Question existingQuestion = questionRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.QUESTION_NOT_FOUND));

        if (!existingQuestion.getPart().getId().equals(request.getPartId())) {
            existingQuestion.setPart(partRepository.findById(request.getPartId())
                    .orElseThrow(() -> new AppException(ErrorCode.PART_NOT_FOUND)));
        }

        if (!existingQuestion.getCategory().getId().equals(request.getCategoryId())) {
            existingQuestion.setCategory(categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND)));
        }

        existingQuestion.setQuestionNumber(request.getQuestionNumber());
        existingQuestion.setContent(request.getContent());
        existingQuestion.setAudioUrl(request.getAudioUrl());
        existingQuestion.setImageUrl(request.getImageUrl());
        existingQuestion.setExplanation(request.getExplanation());

        updateAnswersList(existingQuestion, request.getAnswers());

        Question updatedQuestion = questionRepository.save(existingQuestion);
        return questionMapper.toQuestionResponse(updatedQuestion);
    }

    @Override
    @Transactional
    public QuestionResponse deleteQuestion(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new AppException(ErrorCode.QUESTION_NOT_FOUND));

        QuestionResponse response = questionMapper.toQuestionResponse(question);
        questionRepository.delete(question);
        return response;
    }

    @Override
    public List<QuestionResponse> getAllQuestionsByTest(Long testId) {
        List<Question> questions = questionRepository.findByTestId(testId);

        return questions.stream()
                .map(questionMapper::toQuestionResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.QUESTION_NOT_FOUND));
    }

    private void updateAnswersList(Question existingQuestion, List<AnswerUpdateRequest> requestAnswers) {
        if (requestAnswers == null || requestAnswers.isEmpty()) {
            throw new AppException(ErrorCode.ANSWERS_NOT_EMPTY);
        }

        Map<Long, Answer> existingAnswersMap = existingQuestion.getAnswers().stream()
                .filter(ans -> ans.getId() != null)
                .collect(Collectors.toMap(Answer::getId, ans -> ans));

        existingQuestion.getAnswers().clear();

        for (AnswerUpdateRequest reqAns : requestAnswers) {
            if (reqAns.getId() != null && existingAnswersMap.containsKey(reqAns.getId())) {
                Answer answerToUpdate = existingAnswersMap.get(reqAns.getId());
                answerToUpdate.setContent(reqAns.getContent());
                answerToUpdate.setIsCorrect(reqAns.getIsCorrect());
                existingQuestion.addAnswer(answerToUpdate);
            } else {
                Answer newAnswer = new Answer();
                newAnswer.setContent(reqAns.getContent());
                newAnswer.setIsCorrect(reqAns.getIsCorrect());
                existingQuestion.addAnswer(newAnswer);
            }
        }
    }
}