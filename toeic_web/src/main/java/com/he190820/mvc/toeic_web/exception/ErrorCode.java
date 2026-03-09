package com.he190820.mvc.toeic_web.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Server error"),
    USERNAME_NOT_BLANK (1001, "Username must not be blank"),
    PASSWORD_NOT_BLANK (1002, "Password must not be blank"),
    INVALID_PASSWORD_SIZE (1003, "Password length must be between 8 and 20 characters"),
    INVALID_PASSWORD_PATTERN (1004, "Password must contain at least one uppercase letter, one lowercase letter, and one number"),
    INVALID_DOB_PAST(1005, "Date of birth must be in the past"),
    OLD_PASSWORD_NOT_BLANK (1006, "Old password must not be blank"),
    NEW_PASSWORD_NOT_BLANK (1007, "New password must not be blank"),
    INVALID_NEW_PASSWORD_SIZE (1008, "Password length must be between 8 and 20 characters"),
    INVALID_NEW_PASSWORD_PATTERN (1009, "Password must contain at least one uppercase letter, one lowercase letter, and one number"),
    USER_NOT_FOUND(1010, "User not found"),
    USERNAME_ALREADY_EXISTS(1011, "Username already exists"),
    INVALID_LOGIN(1012, "Username or password is incorrect"),
    INVALID_PASSWORD(1013, "Password is incorrect"),

    ;

    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
