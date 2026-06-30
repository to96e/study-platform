-- Проверить, что тест создался (для topic_id = 25)
SELECT id, title, order_num FROM tests WHERE topic_id = 25;

-- Проверить вопросы теста
SELECT q.id, q.type, LEFT(q.text, 60) AS text, q.order_num
FROM questions q
    JOIN tests t ON q.test_id = t.id
WHERE t.topic_id = 25 AND t.order_num = 1
ORDER BY q.order_num;

-- Проверить варианты ответов для ПЕРВОГО вопроса (используйте РЕАЛЬНЫЙ id вопроса!)
SELECT ao.order_num, LEFT(ao.text, 50) AS text, ao.is_correct, ao.error_type
FROM answer_options ao
WHERE ao.question_id = 13  -- id первого вопроса из предыдущего запроса!
ORDER BY ao.order_num;