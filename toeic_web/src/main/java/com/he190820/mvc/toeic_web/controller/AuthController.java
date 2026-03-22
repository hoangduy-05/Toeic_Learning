package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.user.UserLoginRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public ApiResponse<UserResponse> login(@RequestBody UserLoginRequest loginRequest) {
        ApiResponse<UserResponse> response = new ApiResponse<>();
        UserResponse userResponse = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        response.setResult(userResponse);
        response.setMessage("login success");
        return response;
    }
}
