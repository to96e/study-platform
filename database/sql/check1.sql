-- 1. Проверим, что тесты привязались к теме
SELECT t.title AS test_title, top.title AS topic_title
FROM tests t
         JOIN topics top ON t.topic_id = top.id
WHERE top.id = 1;

-- 2. Посчитаем количество вопросов в каждом тесте
SELECT t.title, COUNT(q.id) as question_count
FROM tests t
         JOIN questions q ON t.id = q.test_id
WHERE t.topic_id = 1
GROUP BY t.id;

-- 3. Проверим типы вопросов в тесте
SELECT q.type, COUNT(*) FROM questions q
                                 JOIN tests t ON q.test_id = t.id
WHERE t.title = 'Основы коллекций: List, Set и контракты'
GROUP BY q.type;