package com.he190820.mvc.toeic_web.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateRequest {
    @NotBlank(message = "USERNAME_NOT_BLANK")
    private String username;
    @NotBlank(message = "EMAIL_NOT_BLANK")
    private String email;
    @NotBlank(message = "PASSWORD_NOT_BLANK")
    @Size(
            min = 8,
            max = 20,
            message = "INVALID_PASSWORD_SIZE"
    )
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).+$",
            message = "INVALID_PASSWORD_PATTERN"
    )
    private String password;
    @NotNull(message = "ROLE_NOT_NULL")
    private Long roleid;

    private LocalDateTime createdAt;
}
