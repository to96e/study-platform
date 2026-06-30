-- Проверить, что тест создался
SELECT id, title, order_num FROM tests WHERE topic_id = 1;

-- Проверить вопросы теста
SELECT q.id, q.type, q.text, q.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
WHERE t.topic_id = 1 AND t.order_num = 1
ORDER BY q.order_num;

-- Проверить варианты ответов для вопроса
SELECT ao.order_num, ao.text, ao.is_correct, ao.error_type
FROM answer_options ao
         JOIN questions q ON ao.question_id = q.id
WHERE q.id = 1
ORDER BY ao.order_num;