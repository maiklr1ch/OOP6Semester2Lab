package com.example.testing.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CreateOptionDto {
    @NotBlank private String text;
    private boolean correct;
}
