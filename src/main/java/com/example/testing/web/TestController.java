package com.example.testing.web;

import com.example.testing.dto.*;
import com.example.testing.service.TestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Контролери замінюють сервлети з Лаби 1. Ролі перевіряє @PreAuthorize,
 * sub користувача беремо з Jwt-принципала — без ручного парсингу токена.
 */
@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class TestController {

    private final TestService service;

    @GetMapping
    public List<TestSummaryDto> list() {
        return service.listTests();
    }

    @GetMapping("/{id}")
    public TestPublicDto getOne(@PathVariable long id) {
        TestPublicDto dto = service.getTestForStudent(id);
        if (dto == null) throw new IllegalArgumentException("Тест не знайдено");
        return dto;
    }

    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Long> create(@Valid @RequestBody CreateTestDto dto,
                                    @AuthenticationPrincipal Jwt jwt) {
        return Map.of("id", service.createTest(dto, jwt.getSubject()));
    }

    @PostMapping("/{id}/attempts")
    @PreAuthorize("hasRole('STUDENT')")
    public AttemptResultDto submit(@PathVariable long id,
                                   @RequestBody SubmitAttemptDto submission,
                                   @AuthenticationPrincipal Jwt jwt) {
        return service.submitAttempt(id, submission, jwt.getSubject());
    }
}
