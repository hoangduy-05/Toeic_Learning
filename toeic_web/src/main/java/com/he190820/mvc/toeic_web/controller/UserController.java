package com.he190820.mvc.toeic_web.controller;

import com.he190820.mvc.toeic_web.apiresponse.ApiResponse;
import com.he190820.mvc.toeic_web.dto.request.user.UserCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.user.UserUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ApiResponse<UserResponse> createUser(@RequestBody @Valid UserCreateRequest userCreateRequest) {
        UserResponse createdUser = userService.createUser(userCreateRequest);
        ApiResponse<UserResponse> response = new ApiResponse<>();
        response.setMessage("Create user successfully");
        response.setResult(createdUser);
        return response;
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<UserResponse> deleteUser(@PathVariable("id") long id) {
        ApiResponse<UserResponse> response = new ApiResponse<>();
        UserResponse userResponse = userService.deleteUser(id);
        response.setMessage("Delete user successfully");
        response.setResult(userResponse);
        return response;
    }

    @PatchMapping("/update/{id}")
    public ApiResponse<UserResponse> updateUser(@PathVariable("id") Long id,@RequestBody UserUpdateRequest userUpdateRequest) {
        ApiResponse<UserResponse> response = new ApiResponse<>();
        UserResponse userResponse = userService.updateUser(id, userUpdateRequest);
        response.setMessage("Update user successfully");
        response.setResult(userResponse);
        return response;
    }

    @GetMapping("/getAll")
    public ApiResponse<List<UserResponse>> getAllUsers(){
        ApiResponse<List<UserResponse>> response = new ApiResponse<>();
        response.setResult(userService.findAll());
        response.setMessage("Get all users successfully");
        return response;
    }





}