package com.he190820.mvc.toeic_web.enums;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // ==========================================
    // SYSTEM / COMMON ERRORS (Prefix 99xx)
    // ==========================================
    UNCATEGORIZED_EXCEPTION(9999, "Server error"),

    // ==========================================
    // USER VALIDATION ERRORS (Prefix 10xx)
    // ==========================================
    USERNAME_NOT_BLANK(1001, "Username must not be blank"),
    EMAIL_NOT_BLANK(1002, "Email address must not be blank"),
    PASSWORD_NOT_BLANK(1003, "Password must not be blank"),
    INVALID_PASSWORD_SIZE(1004, "Password length must be between 8 and 20 characters"),
    INVALID_PASSWORD_PATTERN(1005, "Password must contain at least one uppercase letter, one lowercase letter, and one number"),
    INVALID_DOB_PAST(1006, "Date of birth must be in the past"),
    OLD_PASSWORD_NOT_BLANK(1007, "Old password must not be blank"),
    NEW_PASSWORD_NOT_BLANK(1008, "New password must not be blank"),
    INVALID_NEW_PASSWORD_SIZE(1009, "Password length must be between 8 and 20 characters"),
    INVALID_NEW_PASSWORD_PATTERN(1010, "Password must contain at least one uppercase letter, one lowercase letter, and one number"),

    // ==========================================
    // USER BUSINESS LOGIC / AUTH ERRORS (Prefix 11xx)
    // ==========================================
    USER_NOT_FOUND(1101, "User not found"),
    USERNAME_ALREADY_EXISTS(1102, "Username already exists"),
    INVALID_USERNAME(1103, "Username is incorrect"),
    INVALID_PASSWORD(1104, "Password is incorrect"),
    CREATE_USER_FAILED(1105, "Create user failed"),
    UNAUTHENTICATED(1106, "Unauthenticated. Please log in again"),
    UNAUTHORIZED(1107, "You do not have permission to access this resource"),

    // ==========================================
    // TEST VALIDATION ERRORS (Prefix 20xx)
    // ==========================================
    TEST_TITLE_BLANK(2001, "Test title must not be blank"),
    TEST_DESCRIPTION_BLANK(2002, "Test description must not be blank"),
    TOTAL_QUESTION_INVALID(2003, "Total questions must be between 20 and 200"),
    TEST_DURATION_INVALID(2004, "Test duration must be between 5 and 120 minutes"),
    CREATE_TEST_FAILED(2005,"Create test failed" ),
    TEST_TITLE_INVALID(2006, "Test title must be from 5 to 20 characters"),

    // ==========================================
    // TEST BUSINESS LOGIC (Prefix 22xx)
    // ==========================================
    TEST_NOT_FOUND(2201,"This test doesn't exist"),

    // ==========================================
    // ROLE ERRORS (Prefix 30xx & 33xx)
    // ==========================================
    ROLE_NOT_NULL(3001, "Role must not be null"),
    ROLE_NOT_FOUND(3301, "Role not found"),

    // ==========================================
    // QUESTION VALIDATION ERRORS (Prefix 40xx)
    // ==========================================
    QUESTION_TESTID_NOT_NULL(4001, "Test ID must not be null"),
    QUESTION_PARTID_NOT_NULL(4002, "Part ID must not be null"),
    QUESTION_NUMBER_NOT_NULL(4003, "Question number must not be null"),
    QUESTION_NUMBER_INVALID(4004, "Question number must be greater than 0"),
    QUESTION_CONTENT_BLANK(4005, "Question content must not be blank"),
    ANSWERS_NOT_EMPTY(4006, "A question must have at least one answer"), // Bổ sung

    QUESTION_NOT_BELONG(4007, "This question does not belong to this test"),
    // ==========================================
    // QUESTION BUSINESS LOGIC (Prefix 44xx)
    // ==========================================
    QUESTION_NOT_FOUND(4401, "Question not found"),
    CREATE_QUESTION_FAILED(4402, "Create question failed"),

    // ==========================================
    // ANSWER VALIDATION ERRORS (Prefix 45xx)
    // ==========================================
    ANSWER_CONTENT_NOT_BLANK(4501, "Answer content must not be blank"), // Bổ sung
    IS_CORRECT_NOT_NULL(4502, "isCorrect status must not be null"), // Bổ sung

    // ==========================================
    // PART & CATEGORY ERRORS (Prefix 50xx & 60xx)
    // ==========================================
    PART_NOT_FOUND(5001, "Part not found"),
    INVALID_TOEIC_PART(5002, "TOEIC Part must be between 1 and 7"),
    CATEGORY_NOT_FOUND(6001, "Question category not found"),

    // ==========================================
    // FILE / MEDIA ERRORS (Prefix 70xx)
    // ==========================================
    FILE_UPLOAD_FAILED(7001, "Failed to upload file"),
    FILE_FORMAT_INVALID(7002, "Invalid file format. Only audio (mp3) and images (jpg, png) are allowed"),
    FILE_SIZE_EXCEEDED(7003, "File size exceeds maximum limit"),


    NOT_LOGIN(8001, "Not logged in"),
    TESTID_NULL(8002, "Test ID must not be null"),
    ANSWER_NOT_BELONG_QUESTIOn(8003,"This answer does not belong to this question" );
    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}