INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('"Как оптимизировать код?"', false, 'Это задача оптимизации, а не философский вопрос, разграничивающий парадигмы.', 'oop_vs_procedural', 'A'),
        ('"Кто это делает и как эти сущности взаимодействуют?"', true, 'Верно. ООП моделирует мир через объекты, их состояние и поведение.', NULL, 'B'),
        ('"Сколько памяти займёт программа?"', false, 'Это технический вопрос реализации, не связанный с парадигмой.', NULL, 'C'),
        ('"Какие алгоритмы самые эффективные?"', false, 'Выбор алгоритмов не зависит от парадигмы программирования.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 26 AND t.order_num = 1 AND q.order_num = 1;