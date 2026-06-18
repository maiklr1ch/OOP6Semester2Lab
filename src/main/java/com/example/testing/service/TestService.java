package com.example.testing.service;

import com.example.testing.dto.*;
import com.example.testing.mapper.EntityMapper;
import com.example.testing.model.*;
import com.example.testing.repository.AttemptRepository;
import com.example.testing.repository.SubjectRepository;
import com.example.testing.repository.TestRepository;
import com.example.testing.scoring.ScoringStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

/**
 * @Transactional замінює ручні commit/rollback з Лаби 1
 * Залежності інжектяться через конструктор (@RequiredArgsConstructor від Lombok)
 */
@Service
@RequiredArgsConstructor
public class TestService {

    private final TestRepository testRepository;
    private final SubjectRepository subjectRepository;
    private final AttemptRepository attemptRepository;
    private final EntityMapper mapper;
    private final ScoringStrategy scoring;

    @Transactional(readOnly = true)
    public List<SubjectDto> listSubjects() {
        return mapper.toSubjectDtoList(subjectRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<TestSummaryDto> listTests() {
        return testRepository.findSummaries();
    }

    @Transactional(readOnly = true)
    public TestPublicDto getTestForStudent(long testId) {
        return testRepository.findWithQuestionsById(testId)
                .map(mapper::toPublic)
                .orElse(null);
    }

    @Transactional
    public long createTest(CreateTestDto dto, String teacherSub) {
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new IllegalArgumentException("Предмет не знайдено: " + dto.getSubjectId()));

        Test test = new Test();
        test.setTitle(dto.getTitle());
        test.setSubject(subject);
        test.setCreatedBy(teacherSub);

        for (CreateQuestionDto qd : dto.getQuestions()) {
            Question q = new Question();
            q.setText(qd.getText());
            q.setMultiple(qd.isMultiple());
            for (CreateOptionDto od : qd.getOptions()) {
                AnswerOption o = new AnswerOption();
                o.setText(od.getText());
                o.setCorrect(od.isCorrect());
                q.addOption(o);
            }
            test.addQuestion(q);
        }
        return testRepository.save(test).getId();
    }

    @Transactional
    public AttemptResultDto submitAttempt(long testId, SubmitAttemptDto submission, String studentSub) {
        Test test = testRepository.findWithQuestionsById(testId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не знайдено: " + testId));

        Map<Long, Set<Long>> answers = new HashMap<>();
        if (submission.getAnswers() != null) {
            for (SubmitAnswerDto a : submission.getAnswers()) {
                answers.put(a.getQuestionId(),
                        a.getSelectedOptionIds() == null ? Set.of() : new HashSet<>(a.getSelectedOptionIds()));
            }
        }

        int score = 0;
        for (Question q : test.getQuestions()) {
            score += scoring.score(q, answers.getOrDefault(q.getId(), Set.of()));
        }
        int total = test.getQuestions().size();

        Attempt attempt = new Attempt();
        attempt.setTest(test);
        attempt.setStudentId(studentSub);
        attempt.setScore(score);
        attempt.setTotal(total);
        attempt.setFinishedAt(Instant.now());
        Attempt saved = attemptRepository.save(attempt);

        return AttemptResultDto.builder()
                .attemptId(saved.getId())
                .score(score)
                .total(total)
                .build();
    }
}
