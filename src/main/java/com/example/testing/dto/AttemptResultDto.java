package com.example.testing.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AttemptResultDto {
    private Long attemptId;
    private int score;
    private int total;
}
