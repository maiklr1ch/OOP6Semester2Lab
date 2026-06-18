package com.example.testing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CreateTestDto {
    @NotBlank private String title;
    @NotNull private Long subjectId;
    @NotEmpty @Valid private List<CreateQuestionDto> questions;
}
