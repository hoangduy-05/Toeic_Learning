package com.he190820.mvc.toeic_web.dto.request.useranswer;

import com.he190820.mvc.toeic_web.model.Answer;
import com.he190820.mvc.toeic_web.model.Question;
import com.he190820.mvc.toeic_web.model.UserTestAttempt;
import jakarta.persistence.*;

public class AnswerSubmitionRequest {


    private Long testAttemptId;

    private Long questionId;

    private Long selectedAnswerId;

}
