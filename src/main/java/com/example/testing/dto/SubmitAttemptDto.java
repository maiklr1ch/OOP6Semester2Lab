package com.example.testing.dto;

import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class SubmitAttemptDto {
    private List<SubmitAnswerDto> answers;
}
