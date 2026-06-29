-- ============================================================
-- РАБОЧИЙ СКРИПТ ВСТАВКИ ТЕСТОВ (без переменных)
-- ============================================================

-- 1. Вставка Теста 1
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (25,
        'Основы коллекций: List, Set и контракты',
        'Проверка базового понимания иерархии List/Set, нюансов ArrayList, а также критически важного контракта между equals и hashCode.',
        1);

-- 2. Вопрос 1 (single_choice)
-- Сначала вставляем вопрос
INSERT INTO questions (test_id, type, difficulty, text, explanation, order_num)
SELECT id, 'single_choice', 'basic',
       'Какой интерфейс является КОРНЕМ всех коллекций, хранящих элементы (не пары ключ-значение)?',
       'Иерархия начинается с интерфейса Collection, который определяет базовое поведение для всех коллекций элементов.',
       1
FROM tests
WHERE topic_id = 25 AND order_num = 1;

-- Потом варианты ответов для этого вопроса
INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Iterable', false::boolean, 'Iterable — это основа для перебора, но не корень иерархии хранения.', 'hierarchy_confusion', 'A'),
        ('Collection', true::boolean, 'Верно. Интерфейс Collection расширяет Iterable и является родителем List, Set и Queue.', NULL, 'B'),
        ('Map', false::boolean, 'Map не наследует Collection. Это отдельная ветвь иерархии.', 'hierarchy_confusion', 'C'),
        ('List', false::boolean, 'List — это дочерний интерфейс, а не корень.', 'hierarchy_confusion', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25
  AND t.order_num = 1
  AND q.order_num = 1;

-- 3. Вопрос 2 (multiple_choice)
INSERT INTO questions (test_id, type, difficulty, text, explanation, order_num)
SELECT id, 'multiple_choice', 'applied',
       'Какие утверждения о ArrayList ВЕРНЫ? (Выберите 2)',
       'ArrayList — это надстройка над массивом, обеспечивающая O(1) доступ по индексу и не являющаяся потокобезопасной.',
       2
FROM tests
WHERE topic_id = 25 AND order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('ArrayList синхронизирован и потокобезопасен "из коробки".', false::boolean, 'ArrayList не потокобезопасен. Для этого нужно использовать Collections.synchronizedList.', 'thread_safety_fallacy', 'A'),
        ('ArrayList автоматически расширяется при добавлении элементов сверх capacity.', true::boolean, 'Верно. При переполнении создается новый массив, и данные копируются.', NULL, 'B'),
        ('В основе ArrayList лежит обычный массив (Object[]).', true::boolean, 'Да, ArrayList — это обертка над динамически расширяемым массивом.', NULL, 'C'),
        ('Доступ к элементу по индексу в ArrayList выполняется за O(log n).', false::boolean, 'Доступ по индексу происходит за константное время O(1).', 'complexity_misunderstanding', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25
  AND t.order_num = 1
  AND q.order_num = 2;

-- 4. Вопрос 3 (single_choice)
INSERT INTO questions (test_id, type, difficulty, text, explanation, order_num)
SELECT id, 'single_choice', 'basic',
       'Что произойдет при попытке добавить дубликат в HashSet?',
       'HashSet.add(E e) возвращает false, если такой элемент уже существует (определяется через equals).',
       3
FROM tests
WHERE topic_id = 25 AND order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Будет выброшено исключение.', false::boolean, 'Исключения не будет.', NULL, 'A'),
        ('Элемент заменит существующий.', false::boolean, 'HashSet не заменяет элемент при дублировании (в отличие от Map с ключами).', 'set_vs_map_behavior', 'B'),
        ('Элемент не будет добавлен, метод add() вернет false.', true::boolean, 'Именно так. HashSet использует Map, и при наличии такого же ключа метод put не перезаписывает значение, а add возвращает false.', NULL, 'C'),
        ('Элемент будет добавлен, если у него другой hashCode.', false::boolean, 'Понятие дубликата в Set определяется методами equals. Если объекты равны по equals, они являются дубликатами независимо от hashCode.', 'equals_hashcode_myth', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25
  AND t.order_num = 1
  AND q.order_num = 3;

-- Продолжайте по тому же шаблону для остальных вопросов...