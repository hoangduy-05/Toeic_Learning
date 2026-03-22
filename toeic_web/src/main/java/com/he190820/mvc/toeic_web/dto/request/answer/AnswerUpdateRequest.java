package com.he190820.mvc.toeic_web.dto.request.answer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AnswerUpdateRequest {

    // ID có thể null trong trường hợp admin đang sửa câu hỏi
    // và đột nhiên muốn bấm "Thêm 1 đáp án mới" (ví dụ từ 3 đáp án lên 4 đáp án)
    private Long id;

    @NotBlank(message = "ANSWER_CONTENT_NOT_BLANK")
    private String content;

    @NotNull(message = "IS_CORRECT_NOT_NULL")
    private Boolean isCorrect;

}