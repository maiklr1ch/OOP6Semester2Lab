package com.example.testing.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class TestSummaryDto {
    private Long id;
    private String title;
    private Long subjectId;
    private int questionCount;
}
