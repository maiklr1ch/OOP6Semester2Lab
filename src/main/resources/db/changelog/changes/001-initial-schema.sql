--liquibase formatted sql

--changeset danya:001-create-tables
CREATE TABLE subjects (
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE tests (
    id         BIGSERIAL PRIMARY KEY,
    title      VARCHAR(255) NOT NULL,
    subject_id BIGINT       NOT NULL REFERENCES subjects(id) ON DELETE CASCADE,
    created_by VARCHAR(255) NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE TABLE questions (
    id       BIGSERIAL PRIMARY KEY,
    test_id  BIGINT  NOT NULL REFERENCES tests(id) ON DELETE CASCADE,
    text     TEXT    NOT NULL,
    multiple BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE answer_options (
    id          BIGSERIAL PRIMARY KEY,
    question_id BIGINT  NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    text        TEXT    NOT NULL,
    is_correct  BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE attempts (
    id          BIGSERIAL PRIMARY KEY,
    test_id     BIGINT       NOT NULL REFERENCES tests(id) ON DELETE CASCADE,
    student_id  VARCHAR(255) NOT NULL,
    score       INT,
    total       INT,
    started_at  TIMESTAMP    NOT NULL DEFAULT now(),
    finished_at TIMESTAMP
);

CREATE INDEX idx_tests_subject    ON tests(subject_id);
CREATE INDEX idx_questions_test   ON questions(test_id);
CREATE INDEX idx_options_question ON answer_options(question_id);
CREATE INDEX idx_attempts_student ON attempts(student_id);

--changeset danya:002-seed-data
INSERT INTO subjects(name) VALUES ('Бази даних'), ('ООП');
INSERT INTO tests(title, subject_id, created_by) VALUES ('Вступ до SQL', 1, 'demo-teacher');
INSERT INTO questions(test_id, text, multiple) VALUES
    (1, 'Які з команд відносяться до DML?', TRUE),
    (1, 'Що повертає COUNT(*)?', FALSE);
INSERT INTO answer_options(question_id, text, is_correct) VALUES
    (1, 'INSERT', TRUE), (1, 'SELECT', TRUE), (1, 'CREATE', FALSE), (1, 'DROP', FALSE),
    (2, 'Кількість рядків', TRUE), (2, 'Суму значень', FALSE), (2, 'Назву таблиці', FALSE);
