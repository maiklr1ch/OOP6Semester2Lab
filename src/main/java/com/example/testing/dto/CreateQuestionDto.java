package com.example.testing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CreateQuestionDto {
    @NotBlank private String text;
    private boolean multiple;
    @NotEmpty @Valid private List<CreateOptionDto> options;
}
