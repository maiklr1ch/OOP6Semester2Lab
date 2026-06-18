package com.example.testing.dto;

import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class SubmitAnswerDto {
    private Long questionId;
    private List<Long> selectedOptionIds;
}
