package com.example.testing.mapper;

import com.example.testing.dto.*;
import com.example.testing.model.*;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface EntityMapper {

    SubjectDto toDto(Subject subject);
    List<SubjectDto> toSubjectDtoList(List<Subject> subjects);

    OptionPublicDto toPublic(AnswerOption option);
    QuestionPublicDto toPublic(Question question);
    TestPublicDto toPublic(Test test);
}
