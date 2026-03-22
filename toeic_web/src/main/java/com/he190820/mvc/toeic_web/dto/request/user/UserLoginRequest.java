package com.he190820.mvc.toeic_web.dto.request.user;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserLoginRequest {
    @NotBlank(message = "USERNAME_NOT_BLANK")
    private String username;
    @NotBlank(message = "PASSWORD_NOT_BLANK")
    private String password;

}
