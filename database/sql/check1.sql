-- Проверить ответы для каждого вопроса
SELECT
    q.order_num AS question_num,
    q.type,
    LEFT(q.text, 60) AS question_text,
    ao.order_num AS option_letter,
    LEFT(ao.text, 50) AS option_text,
    ao.is_correct
FROM questions q
    JOIN tests t ON q.test_id = t.id
    JOIN answer_options ao ON q.id = ao.question_id
WHERE t.topic_id = 25 AND t.order_num = 1
ORDER BY q.order_num, ao.order_num;