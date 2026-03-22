package com.he190820.mvc.toeic_web.dto.request.usertestattempt;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StartTestRequest {

    @NotNull(message = "NOT_LOGIN")
    private Long userId;

    @NotNull(message = "TESTID_NULL")
    private Long testId;

}
