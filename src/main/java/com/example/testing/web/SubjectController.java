package com.example.testing.web;

import com.example.testing.dto.SubjectDto;
import com.example.testing.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final TestService service;

    @GetMapping
    public List<SubjectDto> list() {
        return service.listSubjects();
    }
}
