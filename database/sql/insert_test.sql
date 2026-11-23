-- ============================================================
-- СКРИПТ ВСТАВКИ ТЕСТОВ ПО ТЕМЕ 105: "SQL. Продвинутый уровень. Часть 2"
-- ============================================================

-- ============================================================
-- ТЕСТ 1: Транзакции, ACID, уровни изоляции
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (105,
        'Транзакции, ACID, уровни изоляции',
        'Проверка понимания транзакций, свойств ACID и уровней изоляции.',
        1);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Что такое транзакция?',
       NULL,
       'Логическая единица работы, выполняемая целиком или не выполняемая вовсе.',
       1, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Любой SQL запрос.', false, 'Не любой — только в блоке BEGIN/COMMIT.', 'transaction_definition', 'A'),
        ('Логическая единица работы (всё или ничего).', true, 'Верно.', NULL, 'B'),
        ('То же, что и сессия.', false, 'Сессия может содержать много транзакций.', NULL, 'C'),
        ('Сохранённый запрос.', false, 'Это VIEW.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 1;

-- Вопрос 2 (multiple_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'basic',
       'Какие свойства входят в ACID? (Выберите 4)',
       NULL,
       'Atomicity, Consistency, Isolation, Durability.',
       2, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Atomicity (атомарность)', true, 'Верно.', NULL, 'A'),
        ('Consistency (согласованность)', true, 'Верно.', NULL, 'B'),
        ('Isolation (изоляция)', true, 'Верно.', NULL, 'C'),
        ('Durability (долговечность)', true, 'Верно.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 2;

-- Вопрос 3 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какая команда фиксирует транзакцию?',
       NULL,
       '`COMMIT`.',
       3, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`ROLLBACK`', false, 'Отменяет.', 'commit', 'A'),
        ('`COMMIT`', true, 'Верно.', NULL, 'B'),
        ('`SAVEPOINT`', false, 'Точка сохранения.', NULL, 'C'),
        ('`END`', false, 'Не SQL команда.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 3;

-- Вопрос 4 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что такое "грязное чтение" (dirty read)?',
       NULL,
       'Чтение незафиксированных изменений другой транзакции.',
       4, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Чтение удалённых данных.', false, 'Не удалённых.', 'dirty_read', 'A'),
        ('Чтение незафиксированных изменений.', true, 'Верно.', NULL, 'B'),
        ('Повторное чтение с другими результатами.', false, 'Это неповторяющееся чтение.', NULL, 'C'),
        ('Чтение данных с диска.', false, 'Не об этом.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 4;

-- Вопрос 5 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой уровень изоляции по умолчанию в PostgreSQL?',
       NULL,
       '`READ COMMITTED`.',
       5, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`READ UNCOMMITTED`', false, 'Реализован как READ COMMITTED.', 'default_isolation', 'A'),
        ('`READ COMMITTED`', true, 'Верно.', NULL, 'B'),
        ('`REPEATABLE READ`', false, 'Не по умолчанию.', NULL, 'C'),
        ('`SERIALIZABLE`', false, 'Самый строгий.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 5;

-- Вопрос 6 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Что делает `SAVEPOINT`?',
       NULL,
       'Сохраняет промежуточную точку для частичного отката.',
       6, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Фиксирует транзакцию.', false, 'Это COMMIT.', 'savepoint', 'A'),
        ('Создаёт точку для частичного отката.', true, 'Верно.', NULL, 'B'),
        ('Удаляет данные.', false, 'Не удаляет.', NULL, 'C'),
        ('Отключает триггеры.', false, 'Не отключает.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 6;

-- Вопрос 7 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Какая команда отменяет все изменения в транзакции? Заполните пропуск.',
       E'??????;',
    '`ROLLBACK`.',
       7, 1, 'ROLLBACK'
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

-- Вопрос 8 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Какие утверждения о SERIALIZABLE верны? (Выберите 2)',
       NULL,
       'Самый строгий уровень. Может откатить транзакцию при конфликте.',
       8, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Самый строгий уровень изоляции.', true, 'Верно.', NULL, 'A'),
        ('При конфликте может откатить транзакцию.', true, 'Верно.', NULL, 'B'),
        ('Допускает фантомное чтение.', false, 'Не допускает.', 'serializable', 'C'),
        ('Самый быстрый уровень.', false, 'Самый медленный.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 8;

-- Вопрос 9 (sequence, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'basic',
       'Расставьте шаги работы с транзакцией.',
       NULL,
       'BEGIN → операции → COMMIT или ROLLBACK.',
       9, 1, 'C, A, B'
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Выполнить SQL-операции.', true, 'Второй шаг.', 'A'),
        ('B) Завершить транзакцию (`COMMIT` или `ROLLBACK`).', true, 'Третий шаг.', 'B'),
        ('C) Начать транзакцию (`BEGIN`).', true, 'Первый шаг.', 'C')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 9;

-- Вопрос 10 (single_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'analytical',
       'Что такое deadlock в транзакциях?',
       NULL,
       'Две транзакции блокируют друг друга, ожидая освобождения ресурсов.',
       10, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Транзакция выполняется слишком долго.', false, 'Это долгая транзакция.', 'deadlock', 'A'),
        ('Две транзакции взаимно блокируют друг друга.', true, 'Верно.', NULL, 'B'),
        ('Транзакция откатывается автоматически.', false, 'Это может быть следствием.', NULL, 'C'),
        ('Потеря данных при сбое.', false, 'Это нарушение durability.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 1 AND q.order_num = 10;


-- ============================================================
-- ТЕСТ 2: Триггеры, DWH, NoSQL/CAP
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (105,
        'Триггеры, DWH, NoSQL/CAP',
        'Проверка понимания триггеров, хранилищ данных и теоремы CAP.',
        2);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Что такое триггер в SQL?',
       NULL,
       'Код, автоматически выполняемый при событии в таблице.',
       1, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Сохранённый запрос.', false, 'Это VIEW.', 'trigger_definition', 'A'),
        ('Код, выполняемый при событии в таблице.', true, 'Верно.', NULL, 'B'),
        ('Тип индекса.', false, 'Не индекс.', NULL, 'C'),
        ('Пользователь БД.', false, 'Не пользователь.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 1;

-- Вопрос 2 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Когда срабатывает `BEFORE UPDATE` триггер?',
       NULL,
       'Перед обновлением строки (можно изменить NEW).',
       2, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('После обновления строки.', false, 'Это AFTER.', 'before_trigger', 'A'),
        ('Перед обновлением строки.', true, 'Верно.', NULL, 'B'),
        ('Вместо обновления.', false, 'Это INSTEAD OF.', NULL, 'C'),
        ('При создании таблицы.', false, 'Не при создании.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 2;

-- Вопрос 3 (multiple_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'basic',
       'Какие переменные доступны в `FOR EACH ROW` триггере? (Выберите 2)',
       NULL,
       'OLD и NEW.',
       3, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`OLD`', true, 'Верно.', NULL, 'A'),
        ('`NEW`', true, 'Верно.', NULL, 'B'),
        ('`PREV`', false, 'Нет такой.', 'trigger_variables', 'C'),
        ('`CURRENT`', false, 'Нет такой.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 3;

-- Вопрос 4 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Что такое DWH (хранилище данных)?',
       NULL,
       'Система, оптимизированная для анализа больших объёмов данных.',
       4, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Резервная копия базы данных.', false, 'Это backup.', 'dwh', 'A'),
        ('Система для аналитики больших данных.', true, 'Верно.', NULL, 'B'),
        ('Транзакционная база данных.', false, 'Это OLTP.', NULL, 'C'),
        ('Тип NoSQL базы данных.', false, 'Не NoSQL.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 4;

-- Вопрос 5 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Что утверждает теорема CAP?',
       NULL,
       'В распределённой системе можно обеспечить только два из трёх: C, A, P.',
       5, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('NoSQL быстрее SQL.', false, 'Не об этом.', 'cap_theorem', 'A'),
        ('Можно обеспечить только 2 из 3: C, A, P.', true, 'Верно.', NULL, 'B'),
        ('Транзакции всегда согласованы.', false, 'Только часть.', NULL, 'C'),
        ('Данные должны быть в 3 копиях.', false, 'Не об этом.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 5;

-- Вопрос 6 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Что значит "eventual consistency"?',
       NULL,
       'Данные станут согласованными через некоторое время.',
       6, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Данные всегда согласованы.', false, 'Это strong consistency.', 'eventual_consistency', 'A'),
        ('Данные станут согласованными со временем.', true, 'Верно.', NULL, 'B'),
        ('Данные никогда не согласуются.', false, 'Согласуются.', NULL, 'C'),
        ('Транзакции не используются.', false, 'Не об этом.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 6;

-- Вопрос 7 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Какой тип NoSQL БД хранит данные в виде JSON-документов? Заполните пропуск.',
       E'????????-ориентированная БД (например, MongoDB).',
    '`Документо`.',
       7, 1, 'Документо'
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

-- Вопрос 8 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Какие утверждения о схеме "звезда" в DWH верны? (Выберите 2)',
       NULL,
       'Центральная таблица фактов. Измерения — описательные атрибуты.',
       8, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Центральная таблица фактов.', true, 'Верно.', NULL, 'A'),
        ('Таблицы измерений — описательные атрибуты.', true, 'Верно.', NULL, 'B'),
        ('Все таблицы связаны напрямую.', false, 'Через факты.', 'star_schema', 'C'),
        ('Используется для OLTP.', false, 'Для DWH.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 8;

-- Вопрос 9 (sequence, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'applied',
       'Расставьте шаги создания триггера (PostgreSQL).',
       NULL,
       'Создать триггерную функцию → CREATE TRIGGER.',
       9, 1, 'B, A'
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Выполнить `CREATE TRIGGER`.', true, 'Второй шаг.', 'A'),
        ('B) Создать триггерную функцию `CREATE FUNCTION ... RETURNS TRIGGER`.', true, 'Первый шаг.', 'B')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 9;

-- Вопрос 10 (single_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'analytical',
       'К какому типу по CAP относится Cassandra (по умолчанию)?',
       NULL,
       'AP (доступность + устойчивость к разделению).',
       10, 1
FROM tests t WHERE t.topic_id = 105 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('CP', false, 'Жертвует доступностью.', 'cassandra_cap', 'A'),
        ('AP', true, 'Верно.', NULL, 'B'),
        ('CA', false, 'Неустойчива к разделению.', NULL, 'C'),
        ('PA', false, 'Нет такого варианта.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 105 AND t.order_num = 2 AND q.order_num = 10;