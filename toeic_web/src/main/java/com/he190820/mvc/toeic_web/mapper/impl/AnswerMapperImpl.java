package com.he190820.mvc.toeic_web.mapper.impl;

import com.he190820.mvc.toeic_web.dto.request.answer.AnswerCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.answer.AnswerResponse;
import com.he190820.mvc.toeic_web.mapper.AnswerMapper;
import com.he190820.mvc.toeic_web.model.Answer;
import org.springframework.stereotype.Component;

@Component // Đừng quên annotation này nhé
public class AnswerMapperImpl implements AnswerMapper {

    @Override
    public Answer toAnswerEntity(AnswerCreateRequest request) {
        if (request == null) {
            return null;
        }

        Answer answer = new Answer();
        answer.setContent(request.getContent());
        answer.setIsCorrect(request.getIsCorrect());

        // Lưu ý: Không set question ở đây vì mình dùng tính năng
        // addAnswer() ở bên QuestionEntity để tự động map 2 chiều rồi.

        return answer;
    }

    @Override
    public AnswerResponse toAnswerResponse(Answer answer) {
        if (answer == null) {
            return null;
        }

        // Tận dụng @Builder của Lombok đã khai báo ở AnswerResponse
        return AnswerResponse.builder()
                .id(answer.getId())
                .content(answer.getContent())
                .isCorrect(answer.getIsCorrect())
                .build();
    }
}