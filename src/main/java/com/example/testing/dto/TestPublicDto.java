package com.example.testing.dto;

import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class TestPublicDto {
    private Long id;
    private String title;
    private List<QuestionPublicDto> questions;
}
