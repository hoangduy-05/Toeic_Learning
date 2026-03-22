package com.he190820.mvc.toeic_web.dto.request.test;

import com.he190820.mvc.toeic_web.enums.TestStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TestUpdateRequest {
    @NotBlank(message = "TEST_TITLE_BLANK")
    @Size(min = 5, max = 20,message = "TEST_TITLE_INVALID")
    private String title;

    @NotBlank(message = "TEST_DESCRIPTION_BLANK")
    private String description;

    @Min(value = 20, message = "TOTAL_QUESTION_INVALID")
    @Max(value = 200, message = "TOTAL_QUESTION_INVALID")
    private int totalQuestions;

    @Min(value = 5, message = "TEST_DURATION_INVALID")
    @Max(value = 120, message = "TEST_DURATION_INVALID")
    private int durationMinutes;

    private TestStatus status;
}
