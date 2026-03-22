package com.he190820.mvc.toeic_web.dto.response.user;

import com.he190820.mvc.toeic_web.enums.UserStatus;
import com.he190820.mvc.toeic_web.model.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Role role;
    private LocalDateTime createdAt;
    private UserStatus  status;
}
