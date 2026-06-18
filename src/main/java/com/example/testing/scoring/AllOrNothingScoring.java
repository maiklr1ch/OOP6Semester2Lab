package com.example.testing.scoring;

import com.example.testing.model.AnswerOption;
import com.example.testing.model.Question;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class AllOrNothingScoring implements ScoringStrategy {

    @Override
    public int score(Question question, Set<Long> selectedOptionIds) {
        Set<Long> correct = question.getOptions().stream()
                .filter(AnswerOption::isCorrect)
                .map(AnswerOption::getId)
                .collect(Collectors.toSet());
        Set<Long> selected = selectedOptionIds == null ? Set.of() : selectedOptionIds;
        return correct.equals(selected) ? 1 : 0;
    }
}
