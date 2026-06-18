package com.example.testing.dto;

import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class QuestionPublicDto {
    private Long id;
    private String text;
    private boolean multiple;
    private List<OptionPublicDto> options;
}
