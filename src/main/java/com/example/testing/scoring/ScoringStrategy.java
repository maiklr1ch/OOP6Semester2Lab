package com.example.testing.scoring;

import com.example.testing.model.Question;
import java.util.Set;

public interface ScoringStrategy {
    int score(Question question, Set<Long> selectedOptionIds);
}
