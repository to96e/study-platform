-- 1. Таблица тестов
-- Связь с существующей таблицей topics
CREATE TABLE tests (
    id SERIAL PRIMARY KEY,
    topic_id INTEGER NOT NULL REFERENCES topics(id) ON DELETE CASCADE,
    title VARCHAR(255) NOT NULL,          -- "Коллекции: Базовый синтаксис"
    description TEXT,                     -- "Проверка знания иерархий и базовых методов"
    order_num INTEGER NOT NULL DEFAULT 1, -- Порядок тестов в теме (Тест 1, Тест 2...)
    created_at TIMESTAMP DEFAULT now(),
    UNIQUE(topic_id, order_num)          -- Гарантируем уникальный порядок в рамках одной темы
);

-- 2. Таблица вопросов
CREATE TABLE questions (
    id SERIAL PRIMARY KEY,
    test_id INTEGER NOT NULL REFERENCES tests(id) ON DELETE CASCADE,
    type VARCHAR(30) NOT NULL CHECK (type IN ('single_choice', 'multiple_choice', 'code_analysis', 'sequence', 'fill_gap')),
    difficulty VARCHAR(20) NOT NULL CHECK (difficulty IN ('basic', 'applied', 'analytical')),
    text TEXT NOT NULL,                   -- Текст вопроса
    code_snippet TEXT,                    -- Код для анализа, если требуется (для code_analysis, fill_gap)
    explanation TEXT NOT NULL,            -- Подробное объяснение правильного ответа
    points INTEGER NOT NULL DEFAULT 1,
    order_num INTEGER NOT NULL DEFAULT 1,
    UNIQUE(test_id, order_num)
);

-- 3. Варианты ответов
-- Храним только варианты для single_choice, multiple_choice. Для sequence/fill_gap логика в другой структуре.
CREATE TABLE answer_options (
    id SERIAL PRIMARY KEY,
    question_id INTEGER NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    text TEXT NOT NULL,                   -- Текст варианта
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    feedback TEXT NOT NULL DEFAULT '',    -- Почему это верно / неверно (обучающий фидбек)
    error_type VARCHAR(50),              -- Тип ошибки (например, 'null_vs_empty', 'contract_equals_hashcode')
    order_num CHAR(1) NOT NULL           -- Буква A, B, C, D...
);

-- 4. История попыток прохождения тестов пользователем
CREATE TABLE test_attempts (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,            -- Предполагаем, что есть какая-то таблица users(id)
    test_id INTEGER NOT NULL REFERENCES tests(id) ON DELETE CASCADE,
    started_at TIMESTAMP DEFAULT now(),
    completed_at TIMESTAMP,
    score INTEGER DEFAULT 0,             -- Процент или кол-во баллов
    status VARCHAR(20) DEFAULT 'in_progress' CHECK (status IN ('in_progress', 'completed'))
);

-- 5. Детализация ответов пользователя по каждому вопросу в попытке
CREATE TABLE user_answers (
    id SERIAL PRIMARY KEY,
    attempt_id INTEGER NOT NULL REFERENCES test_attempts(id) ON DELETE CASCADE,
    question_id INTEGER NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    user_response JSONB,                 -- Универсальное хранение: ['A','C'] для выбора, [1,2,3] для последовательности, "HashMap" для fill_gap
    is_correct BOOLEAN NOT NULL,
    error_type VARCHAR(50),              -- Копируем тип ошибки из answer_options для аналитики
    answered_at TIMESTAMP DEFAULT now()
);

-- 6. Статистика по темам (Materialized View или кэш-таблица)
-- Позволяет быстро отслеживать прогресс пользователя по теме без расчета каждый раз
CREATE TABLE user_topic_stats (
    user_id INTEGER NOT NULL,
    topic_id INTEGER NOT NULL REFERENCES topics(id) ON DELETE CASCADE,
    total_attempts INTEGER DEFAULT 0,
    best_score INTEGER DEFAULT 0,
    avg_score NUMERIC(5,2) DEFAULT 0,
    weak_error_types JSONB,              -- {"contract_equals_hashcode": 5, "null_vs_empty": 2}
    last_attempt_at TIMESTAMP,
    PRIMARY KEY(user_id, topic_id)
);

-- Индексы для оптимизации
CREATE INDEX idx_tests_topic_order ON tests(topic_id, order_num);
CREATE INDEX idx_questions_test_order ON questions(test_id, order_num);
CREATE INDEX idx_answer_opts_question ON answer_options(question_id);
CREATE INDEX idx_attempts_user_test ON test_attempts(user_id, test_id);
CREATE INDEX idx_user_answers_attempt ON user_answers(attempt_id);
CREATE INDEX idx_user_answers_error ON user_answers(error_type);