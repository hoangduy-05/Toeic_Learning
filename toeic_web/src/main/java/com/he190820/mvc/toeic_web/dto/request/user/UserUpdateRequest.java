package com.he190820.mvc.toeic_web.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {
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

}
