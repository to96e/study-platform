-- ============================================================
-- СКРИПТ ВСТАВКИ ТЕСТОВ ПО ТЕМЕ 49: "LinkedList"
-- ============================================================

-- ============================================================
-- ТЕСТ 1: Основы LinkedList, внутреннее устройство, методы
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (49,
        'Основы LinkedList, внутреннее устройство, методы',
        'Проверка базового понимания структуры двусвязного списка, методов List/Deque и временной сложности.',
        1);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'На какой структуре данных основан `LinkedList`?',
       NULL,
       'Двусвязный список: каждый узел хранит ссылки на prev и next.',
       1, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Динамический массив.', false, 'Массив — ArrayList.', 'linkedlist_structure', 'A'),
        ('Двусвязный список.', true, 'Верно. Узлы Node с prev/next.', NULL, 'B'),
        ('Хеш-таблица.', false, 'Хеш-таблица — HashMap.', NULL, 'C'),
        ('Бинарное дерево.', false, 'Дерево — TreeMap/TreeSet.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 1;

-- Вопрос 2 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какая временная сложность `get(index)` в LinkedList?',
       NULL,
       'Требуется пройти от начала или конца — O(n).',
       2, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('O(1)', false, 'O(1) — у ArrayList.', 'linkedlist_get', 'A'),
        ('O(n)', true, 'Верно. Проход от first или last.', NULL, 'B'),
        ('O(log n)', false, 'Нет бинарного поиска.', NULL, 'C'),
        ('O(n^2)', false, 'Не квадратичная.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 2;

-- Вопрос 3 (multiple_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'basic',
       'Какие интерфейсы реализует `LinkedList`? (Выберите 2)',
       NULL,
       'List и Deque.',
       3, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`List`', true, 'Верно.', NULL, 'A'),
        ('`Deque`', true, 'Верно. С Java 6.', NULL, 'B'),
        ('`Set`', false, 'Set — для уникальных элементов.', 'linkedlist_interfaces', 'C'),
        ('`Map`', false, 'Map — для пар ключ-значение.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 3;

-- Вопрос 4 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что делает метод `push()` в LinkedList?',
       E'LinkedList<String> list = new LinkedList<>();\nlist.push("A");\nlist.push("B");\nSystem.out.println(list);',
    '`push()` — аналог `addFirst()` (LIFO). Результат: [B, A].',
       4, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Добавляет в конец списка.', false, 'Это `add()` или `offer()`.', 'linkedlist_push', 'A'),
        ('Добавляет в начало списка (LIFO).', true, 'Верно. Эквивалент `addFirst()`.', NULL, 'B'),
        ('Удаляет первый элемент.', false, 'Это `pop()`.', NULL, 'C'),
        ('Возвращает первый элемент без удаления.', false, 'Это `peek()`.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 4;

-- Вопрос 5 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Чем `poll()` отличается от `remove()` в LinkedList?',
       NULL,
       '`poll()` возвращает null для пустого списка; `remove()` бросает исключение.',
       5, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Ничем, оба удаляют первый элемент.', false, 'Поведение при пустом списке разное.', 'poll_vs_remove', 'A'),
        ('`poll()` возвращает null если пуст, `remove()` — исключение.', true, 'Верно. `NoSuchElementException`.', NULL, 'B'),
        ('`remove()` удаляет последний элемент.', false, 'Это `removeLast()`.', NULL, 'C'),
        ('`poll()` работает только с очередью.', false, 'LinkedList реализует Deque.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 5;

-- Вопрос 6 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Какая временная сложность `addFirst()` и `addLast()`?',
       NULL,
       'Прямой доступ к first/last — O(1).',
       6, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('O(n)', false, 'Поиск не нужен.', 'linkedlist_add_first', 'A'),
        ('O(1)', true, 'Верно. Прямые ссылки first/last.', NULL, 'B'),
        ('O(log n)', false, 'Не логарифмическая.', NULL, 'C'),
        ('Амортизированное O(1)', false, 'У LinkedList нет расширений.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 6;

-- Вопрос 7 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Какой метод возвращает итератор, обходящий LinkedList с конца? Заполните пропуск.',
       E'Iterator<String> it = list.???????????();',
    '`descendingIterator()` — обходит список в обратном порядке.',
       7, 1, 'descendingIterator'
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

-- Вопрос 8 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Какие утверждения о памяти LinkedList верны? (Выберите 2)',
       NULL,
       'Узлы разбросаны по куче (cache unfriendly). Каждый узел хранит prev/next.',
       8, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Каждый узел хранит ссылки на prev и next.', true, 'Верно. Дополнительные затраты.', NULL, 'A'),
        ('Элементы лежат в непрерывной памяти.', false, 'Это ArrayList.', 'linkedlist_memory', 'B'),
        ('Памяти на элемент тратится больше, чем в ArrayList.', true, 'Верно. 2 ссылки + объект узла.', NULL, 'C'),
        ('LinkedList не хранит size.', false, 'Хранит `transient int size`.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 8;

-- Вопрос 9 (sequence, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'basic',
       'Расставьте шаги вставки узла в начало LinkedList.',
       NULL,
       'Создать Node → установить prev/next → обновить first.',
       9, 1, 'C, B, A'
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Обновить ссылку `first` на новый узел.', true, 'Третий шаг.', 'A'),
        ('B) Установить `newNode.next = oldFirst`, `oldFirst.prev = newNode`.', true, 'Второй шаг.', 'B'),
        ('C) Создать новый узел `newNode` с item.', true, 'Первый шаг.', 'C')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 9;

-- Вопрос 10 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Почему цикл `for (int i=0; i<list.size(); i++) list.get(i)` медленный для LinkedList?',
       NULL,
       'Каждый `get(i)` начинает обход сначала — O(n^2) в сумме.',
       10, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`size()` вызывается на каждой итерации.', false, 'Это тоже, но главное — `get()` O(n).', 'linkedlist_for_loop', 'A'),
        ('Каждый `get(i)` проходит список заново — O(n^2).', true, 'Верно. Используйте for-each.', NULL, 'B'),
        ('LinkedList не поддерживает доступ по индексу.', false, 'Поддерживает, но медленно.', NULL, 'C'),
        ('`get()` выбрасывает исключение.', false, 'Не выбрасывает.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 1 AND q.order_num = 10;


-- ============================================================
-- ТЕСТ 2: Deque методы, ListIterator, сравнение с ArrayList
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (49,
        'Deque методы, ListIterator, сравнение с ArrayList',
        'Проверка понимания использования LinkedList как очереди/стека, ListIterator и выбора между LinkedList и ArrayList.',
        2);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой метод удаляет и возвращает последний элемент (без исключения)?',
       NULL,
       '`pollLast()` — возвращает null, если список пуст.',
       1, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`removeLast()`', false, 'Бросает исключение при пустом.', 'polllast_vs_removelast', 'A'),
        ('`pollLast()`', true, 'Верно. Возвращает null, если пуст.', NULL, 'B'),
        ('`getLast()`', false, 'Не удаляет.', NULL, 'C'),
        ('`peekLast()`', false, 'Не удаляет.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 1;

-- Вопрос 2 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что делает этот код?',
       E'LinkedList<String> list = new LinkedList<>();\nlist.add("A"); list.add("B"); list.add("C");\nSystem.out.println(list.pollFirst());\nSystem.out.println(list.pollLast());',
    'Удаляет и возвращает первый ("A") и последний ("C").',
       2, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A и C', true, 'Верно. Остаётся [B].', NULL, 'A'),
        ('A и B', false, '`pollLast()` — последний элемент.', 'poll_first_last', 'B'),
        ('C и A', false, 'Порядок не такой.', NULL, 'C'),
        ('B и C', false, 'Первый — A.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 2;

-- Вопрос 3 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Какие утверждения о `ListIterator` в LinkedList верны? (Выберите 2)',
       NULL,
       'Вставка через `ListIterator.add()` — O(1). Итератор fail-fast.',
       3, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Вставка через `ListIterator.add()` — O(1) в LinkedList.', true, 'Верно. Не нужно сдвигать элементы.', NULL, 'A'),
        ('Итератор fail-fast.', true, 'Верно. `ConcurrentModificationException`.', NULL, 'B'),
        ('Может обходить только вперёд.', false, 'ListIterator двунаправленный.', 'listiterator_bidirectional', 'C'),
        ('Не поддерживает `set()`.', false, 'Поддерживает.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 3;

-- Вопрос 4 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Что такое кэш-локальность (cache locality) и как она влияет на LinkedList?',
       NULL,
       'Узлы разбросаны по памяти, кэш-промахи замедляют обход.',
       4, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('LinkedList хранит данные в непрерывной памяти.', false, 'Это ArrayList.', 'cache_locality', 'A'),
        ('Узлы LinkedList разбросаны по куче, что ухудшает производительность обхода.', true, 'Верно. Много cache miss.', NULL, 'B'),
        ('LinkedList автоматически сортирует элементы.', false, 'Не сортирует.', NULL, 'C'),
        ('Кэш-локальность не влияет на производительность.', false, 'Влияет.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 4;

-- Вопрос 5 (fill_gap, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'applied',
       'Какой метод LinkedList удаляет и возвращает первый элемент как стек? Заполните пропуск.',
       E'LinkedList<String> stack = new LinkedList<>();\nstack.push("A");\nString top = stack.?????();',
    '`pop()` — эквивалент `removeFirst()`.',
       5, 1, 'pop'
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

-- Вопрос 6 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Когда LinkedList предпочтительнее ArrayList?',
       NULL,
       'При частых вставках/удалениях в начале списка.',
       6, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('При частом доступе по индексу.', false, 'Доступ O(n) — лучше ArrayList.', 'linkedlist_vs_arraylist', 'A'),
        ('При частых вставках/удалениях в начале.', true, 'Верно. O(1) против O(n) у ArrayList.', NULL, 'B'),
        ('При необходимости экономии памяти.', false, 'LinkedList потребляет больше памяти.', NULL, 'C'),
        ('При работе с примитивами.', false, 'Оба работают с объектами.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 6;

-- Вопрос 7 (multiple_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'analytical',
       'Какие операции в LinkedList выполняются за O(1)? (Выберите 2)',
       NULL,
       '`addFirst()`, `pollFirst()` — работа с началом/концом.',
       7, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`addFirst(E e)`', true, 'Верно.', NULL, 'A'),
        ('`pollFirst()`', true, 'Верно.', NULL, 'B'),
        ('`get(int index)`', false, 'O(n).', 'linkedlist_o1', 'C'),
        ('`remove(Object o)`', false, 'O(n) — поиск.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 7;

-- Вопрос 8 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что выведет этот код?',
       E'LinkedList<Integer> list = new LinkedList<>(List.of(1,2,3));\nlist.addFirst(0);\nlist.removeLast();\nSystem.out.println(list);',
    'После addFirst: [0,1,2,3]. removeLast: удалён 3 → [0,1,2].',
       8, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('[0, 1, 2]', true, 'Верно.', NULL, 'A'),
        ('[0, 1, 2, 3]', false, 'Последний удалён.', NULL, 'B'),
        ('[1, 2, 3]', false, 'Добавлен 0 в начало.', NULL, 'C'),
        ('[0, 1, 3]', false, 'Удалён последний, а не второй.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 8;

-- Вопрос 9 (sequence, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'applied',
       'Расставьте шаги удаления узла из середины LinkedList.',
       NULL,
       'Найти узел → переназначить ссылки prev/next → обнулить ссылки удаляемого узла.',
       9, 1, 'B, A, C'
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Переназначить `prev.next = next`, `next.prev = prev`.', true, 'Второй шаг.', 'A'),
        ('B) Найти узел для удаления (по индексу или значению).', true, 'Первый шаг.', 'B'),
        ('C) Обнулить ссылки удаляемого узла для GC.', true, 'Третий шаг.', 'C')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 9;

-- Вопрос 10 (single_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'analytical',
       'Почему LinkedList не имеет метода `ensureCapacity()`?',
       NULL,
       'Ёмкость не ограничена и не требует предварительного выделения — узлы создаются динамически.',
       10, 1
FROM tests t WHERE t.topic_id = 49 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('LinkedList всегда имеет capacity 10.', false, 'Нет capacity.', 'linkedlist_no_capacity', 'A'),
        ('Узлы создаются динамически, предварительное выделение памяти не требуется.', true, 'Верно. Нет внутреннего массива.', NULL, 'B'),
        ('Метод `ensureCapacity()` deprecated.', false, 'Не deprecated.', NULL, 'C'),
        ('LinkedList всегда ограничен 1000 элементами.', false, 'Ограничен только памятью.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 49 AND t.order_num = 2 AND q.order_num = 10;