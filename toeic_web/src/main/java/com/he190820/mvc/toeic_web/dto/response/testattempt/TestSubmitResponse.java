package com.he190820.mvc.toeic_web.dto.response.testattempt;

import com.he190820.mvc.toeic_web.dto.response.useranswer.UserAnswerResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestSubmitResponse {
    private List<UserAnswerResponse> userAnswers;
}
