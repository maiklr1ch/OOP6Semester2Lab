package com.example.testing.repository;

import com.example.testing.dto.TestSummaryDto;
import com.example.testing.model.Test;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TestRepository extends JpaRepository<Test, Long> {

    @Query("""
            select new com.example.testing.dto.TestSummaryDto(
                t.id, t.title, t.subject.id, size(t.questions))
            from Test t
            order by t.createdAt desc
            """)
    List<TestSummaryDto> findSummaries();

    /** Тягнемо тест разом із запитаннями й варіантами одним запитом (без N+1). */
    @EntityGraph(attributePaths = {"questions", "questions.options"})
    Optional<Test> findWithQuestionsById(Long id);
}
