package com.he190820.mvc.toeic_web.dto.response.test;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestResponse {

    private Long id;

    private String title;

    private String description;

    private int totalQuestions;

    private int durationMinutes;

    private LocalDateTime createdAt;

}
