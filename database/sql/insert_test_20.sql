-- ============================================================
-- СКРИПТ ВСТАВКИ ТЕСТОВ ПО ТЕМЕ 20: "Типы данных"
-- ============================================================

-- ============================================================
-- ТЕСТ 1: Основы примитивов, ссылочных типов и var
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (20,
        'Основы примитивов, ссылочных типов и var',
        'Проверка базового понимания классификации типов, размеров примитивов, работы ссылок и ключевого слова var.',
        1);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'В Java все типы данных делятся на две большие группы. Какие?',
       NULL,
       'Это фундаментальное разделение в Java. Все типы являются либо примитивами (хранят значение), либо ссылочными (хранят адрес объекта).',
       1, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Статические и динамические', false, 'Это характеристика типизации языка в целом, а не классификация типов данных.', NULL, 'A'),
        ('Простые и сложные', false, 'Это слишком общая и неформальная классификация. В Java приняты термины "примитивные" и "ссылочные".', NULL, 'B'),
        ('Примитивные и ссылочные', true, 'Верно. 8 примитивных типов и всё остальное — классы, интерфейсы, массивы, перечисления.', NULL, 'C'),
        ('Стековые и кучные', false, 'Это места хранения данных в памяти, а не названия групп типов, хотя примитивы часто и хранятся в стеке.', 'memory_model_confusion', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 1;

-- Вопрос 2 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой размер в памяти и диапазон значений у типа short?',
       NULL,
       'Важно знать точные характеристики примитивных типов.',
       2, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('1 байт, от -128 до 127', false, 'Это характеристики типа byte.', 'primitive_size_confusion', 'A'),
        ('2 байта, от -32 768 до 32 767', true, 'Верно. short занимает 2 байта.', NULL, 'B'),
        ('4 байта, от -2³¹ до 2³¹-1', false, 'Это характеристики типа int.', 'primitive_size_confusion', 'C'),
        ('2 байта, от 0 до 65 535', false, 'Такой диапазон у типа char, который тоже занимает 2 байта, но он беззнаковый.', 'primitive_signed_unsigned_confusion', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 2;

-- Вопрос 3 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Будет ли скомпилирован и выполнен этот код?',
       E'float price = 19.99;\nSystem.out.println(price);',
    'Литералы с плавающей точкой по умолчанию являются double. Типичная ошибка новичков — забывать суффикс f для float.',
       3, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, выведет "19.99"', false, 'Код не скомпилируется из-за несоответствия типов.', NULL, 'A'),
        ('Нет, ошибка компиляции: incompatible types: possible lossy conversion from double to float', true, 'Верно. Литерал 19.99 — это double. Неявное преобразование double к float невозможно, так как это narrowing и ведёт к потере точности.', 'literal_suffix_error', 'B'),
        ('Да, выведет "19.99f"', false, 'Суффикс f нужно указывать в исходном коде, программа его сама не добавит.', NULL, 'C'),
        ('Нет, ошибка выполнения: ClassCastException', false, 'Ошибка происходит на этапе компиляции, а не выполнения, и её тип — не ClassCastException.', 'compile_vs_runtime_error', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 3;

-- Вопрос 4 (multiple_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'analytical',
       'Какие утверждения о ссылочных типах в Java верны? (Выберите 2)',
       NULL,
       'Понимание поведения ссылок — ключ к работе с объектами. Важно отличать копирование ссылки от копирования объекта.',
       4, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Ссылочная переменная хранит сам объект.', false, 'Она хранит адрес (ссылку) на объект в куче. Сам объект находится отдельно.', 'reference_vs_object_confusion', 'A'),
        ('При присваивании одной ссылочной переменной другой копируется адрес объекта, а не сам объект.', true, 'Верно. Поэтому через обе переменные мы будем работать с одним и тем же объектом в куче.', NULL, 'B'),
        ('Массивы в Java являются примитивными типами, так как хранят однородные данные.', false, 'Массивы — это объекты, следовательно, ссылочный тип.', 'array_type_confusion', 'C'),
        ('String — это ссылочный тип, несмотря на некоторые особенности поведения.', true, 'Верно. String — это класс, поэтому переменная типа String хранит ссылку.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 4;

-- Вопрос 5 (fill_gap, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'applied',
       'Какой суффикс нужно добавить к целочисленному литералу, чтобы он гарантированно стал типом long? Заполните пропуск в коде.',
       E'long bigNumber = 10_000_000_000?;',
    'Суффикс L (или l, но L предпочтительнее) явно указывает компилятору, что литерал должен быть типа long. Без него число 10_000_000_000 будет воспринято как int, что вызовет ошибку компиляции, так как оно выходит за пределы int.',
       5, 1, 'L'
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

-- Вопрос 6 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Ключевое слово var было введено в Java 10. Какие утверждения о нём верны? (Выберите 2)',
       NULL,
       'var улучшает читаемость, но имеет чёткие ограничения. Типичные ошибки — попытка использовать его для полей класса или без инициализации.',
       6, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('var можно использовать для полей класса, если они сразу инициализированы.', false, 'var разрешён только для локальных переменных (внутри методов, циклов, блоков).', 'var_scope_error', 'A'),
        ('Тип переменной, объявленной как var, определяется компилятором на этапе компиляции и не может быть изменён.', true, 'Верно. Java остаётся строго типизированным языком. Вывод типа происходит один раз.', NULL, 'B'),
        ('Использование var обязательно требует немедленной инициализации переменной.', true, 'Верно. Компилятор должен "видеть", какой тип выводить.', NULL, 'C'),
        ('var позволяет переменной менять свой тип во время выполнения, упрощая работу с разными данными.', false, 'Это было бы динамической типизацией. В Java тип переменной, объявленной через var, строго фиксирован после вывода.', 'dynamic_vs_static_typing', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 6;

-- Вопрос 7 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Чему равно значение по умолчанию для поля класса типа boolean, которое не было явно инициализировано?',
       NULL,
       'В отличие от локальных переменных, поля класса получают значения по умолчанию. Для boolean это false.',
       7, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('true', false, 'Значение по умолчанию всегда false.', NULL, 'A'),
        ('false', true, 'Верно. Как и для числовых типов значение по умолчанию 0, так и для boolean — false.', NULL, 'B'),
        ('null', false, 'null — значение по умолчанию для ссылочных типов, а boolean — примитивный.', 'primitive_vs_reference_default', 'C'),
        ('Код не скомпилируется, так как переменная не инициализирована.', false, 'Это правило для локальных переменных, а не для полей класса.', 'local_vs_field_default', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 7;

-- Вопрос 8 (sequence, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'applied',
       'Расположите типы данных в порядке возрастания размера в памяти, который они занимают.',
       NULL,
       'Проверка знания точных размеров примитивов.',
       8, 1, 'A, C, D, B'
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) byte', true, '1 байт — самый маленький целочисленный тип.', 'A'),
        ('B) double', true, '8 байт — самый большой из представленных.', 'B'),
        ('C) char', true, '2 байта — больше byte, но не целочисленный в обычном смысле.', 'C'),
        ('D) int', true, '4 байта — стандартный целочисленный тип.', 'D')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 8;

-- Вопрос 9 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что произойдёт в результате выполнения этого кода?',
       E'int[] arr1 = {1, 2, 3};\nint[] arr2 = arr1;\narr2[0] = 999;\nSystem.out.println(arr1[0]);',
    'Отличная демонстрация работы ссылочных типов. Переменная arr2 копирует ссылку, а не сам массив. Изменение через одну ссылку видно через другую.',
       9, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('1', false, 'Если бы массивы были примитивами или arr2 был бы копией, было бы 1. Но это не так.', 'reference_vs_copy_confusion', 'A'),
        ('999', true, 'Верно. Обе переменные arr1 и arr2 ссылаются на один и тот же объект массива в куче.', NULL, 'B'),
        ('0', false, 'Значение по умолчанию для int — 0. Но здесь массив был явно инициализирован.', NULL, 'C'),
        ('Ошибка выполнения: NullPointerException', false, 'Ошибки нет, так как arr1 инициализирован и ссылка на объект существует.', 'null_pointer_fear', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 9;

-- Вопрос 10 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Каким символом заканчивается литерал типа char?',
       NULL,
       'Синтаксис Java: строки в двойных кавычках ("), символы в одинарных ('').',
       10, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Двойными кавычками: "A"', false, 'Двойные кавычки используются для литералов типа String.', 'string_vs_char_literal', 'A'),
        ('Одинарными кавычками: ''A''', true, 'Верно. char — это ровно один символ в одинарных кавычках.', NULL, 'B'),
        ('Обратными кавычками: A', false, 'Такой синтаксис не используется в Java для литералов char.', NULL, 'C'),
        ('Круглыми скобками: (A)', false, 'Скобки используются для приведения типов (casting).', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 1 AND q.order_num = 10;

-- ============================================================
-- ТЕСТ 2: Преобразования, обёртки и граничные случаи
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (20,
        'Преобразования, обёртки и граничные случаи',
        'Углублённая проверка преобразований типов, autoboxing/unboxing, классов-обёрток и граничных случаев, включая уязвимости и падения.',
        2);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Как называется автоматическое преобразование int в long в Java?',
       NULL,
       'Это один из базовых терминов, который нужно знать.',
       1, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Явное преобразование (Narrowing)', false, 'int к long не требует явного указания и не является сужением.', 'narrowing_vs_widening', 'A'),
        ('Автоупаковка (Autoboxing)', false, 'Это термин для конвертации между примитивом и его классом-обёрткой (например, int -> Integer).', 'conversion_terminology_confusion', 'B'),
        ('Неявное расширяющее преобразование (Widening)', true, 'Верно. Преобразование меньшего типа к большему происходит автоматически и без потери данных.', NULL, 'C'),
        ('Приведение типов (Type Casting)', false, 'Casting — это всегда явное действие, записываемое в коде, например (int).', 'conversion_terminology_confusion', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 1;

-- Вопрос 2 (code_analysis, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'analytical',
       'Каков будет результат вывода в консоль?',
       E'double pi = 3.14159;\nint number = (int) pi;\nSystem.out.println(number);',
    'Проверка понимания того, как narrowing преобразование работает с дробными числами: дробная часть просто отбрасывается, округления не происходит.',
       2, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('3', true, 'Верно. Casting double к int просто отсекает всё после запятой.', 'narrowing_double_to_int', 'A'),
        ('3.0', false, 'Переменная number типа int, поэтому она не может хранить дробную часть.', NULL, 'B'),
        ('4', false, 'Округления по математическим правилам не происходит.', 'narrowing_rounding_misunderstanding', 'C'),
        ('Ошибка компиляции: incompatible types', false, 'Код написан корректно, так как используется явное приведение (int).', 'casting_syntax_misunderstanding', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 2;

-- Вопрос 3 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой класс-обёртка соответствует примитивному типу char?',
       NULL,
       'Проверка прямого соответствия "примитив-обёртка".',
       3, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Char', false, 'В Java классы-обёртки пишутся с заглавной буквы, но для char есть особенность.', 'wrapper_naming_error', 'A'),
        ('Character', true, 'Верно. Полное имя класса, соответствующего char.', NULL, 'B'),
        ('String', false, 'String — это не обёртка, а полноценный класс для работы со строками (последовательностями символов).', 'string_vs_char_wrapper', 'C'),
        ('CharArray', false, 'Это массив символов, а не класс-обёртка для одного char.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 3;

-- Вопрос 4 (multiple_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'analytical',
       'Какие проблемы могут возникнуть при активном использовании Autoboxing и Unboxing? (Выберите 2)',
       NULL,
       'Autoboxing удобен, но создаёт накладные расходы по производительности и может привести к NullPointerException, что является очень частой ошибкой.',
       4, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Снижение производительности из-за создания лишних объектов-обёрток в циклах.', true, 'Верно. Постоянная упаковка/распаковка в интенсивных вычислениях может замедлить программу.', 'autoboxing_performance', 'A'),
        ('Ошибка компиляции, если попытаться запаковать примитив в обёртку неявно.', false, 'Наоборот, autoboxing — это и есть неявная упаковка, она не требует явных действий и компилируется успешно.', NULL, 'B'),
        ('NullPointerException при попытке unboxing-а null-ссылки на обёртку.', true, 'Верно. Очень частая и опасная ошибка: Integer x = null; int y = x; приведёт к NPE.', 'unboxing_null_npe', 'C'),
        ('Невозможность использовать обёртки с дженериками.', false, 'Прямо противоположное: обёртки как раз и нужны, чтобы использовать примитивы в дженериках, например List<Integer>.', 'generics_and_wrappers_confusion', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 4;

-- Вопрос 5 (fill_gap, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'applied',
       'Заполните пропуск в коде, чтобы корректно преобразовать double в int.',
       E'double value = 9.99;\nint result = (???) value;',
    'Для явного сужающего преобразования (narrowing) необходимо использовать оператор приведения типа (cast) с указанием целевого типа в скобках.',
       5, 1, 'int'
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

-- Вопрос 6 (sequence, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'analytical',
       'Расставьте шаги алгоритма в правильном порядке для корректного и безопасного сложения двух Integer, один из которых может быть null.',
       NULL,
       'Отработка типичной проблемы unboxing null, которая была затронута в этом и предыдущем тестах (спиральность). Учит защитному программированию.',
       6, 1, 'A, C, B'
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Проверить, что оба объекта Integer не равны null.', true, 'Это первый и обязательный шаг для безопасной работы.', 'A'),
        ('B) Выполнить сложение и получить результат.', true, 'Непосредственные вычисления производятся только после всех проверок.', 'B'),
        ('C) Распаковать (unbox) объекты Integer в int.', true, 'Распаковка безопасна только после того, как мы убедились, что ссылки не null.', 'C')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 6;

-- Вопрос 7 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Будет ли этот код скомпилирован и успешно выполнен?',
       E'Long val = 10;\nint result = val;\nSystem.out.println(result);',
    'Проверка тонкого момента: autoboxing работает только между примитивом и его прямым классом-обёрткой. int -> Integer, но не int -> Long.',
       7, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, выведет "10".', false, 'Autoboxing не настолько гибок, чтобы преобразовывать один тип обёртки в другой примитив.', 'autoboxing_wrong_type', 'A'),
        ('Ошибка компиляции: incompatible types.', true, 'Верно. Long не может быть неявно преобразован в int. Нужно явно написать int result = val.intValue(); или (int) от примитива.', 'autoboxing_wrong_type', 'B'),
        ('Ошибка выполнения: ClassCastException.', false, 'Ошибка будет обнаружена на этапе компиляции.', NULL, 'C'),
        ('Да, выведет "10.0".', false, 'result объявлен как int и не может хранить дробную часть.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 7;

-- Вопрос 8 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'В классе объявлено поле String message;. Какое значение будет у message до первого присваивания?',
       NULL,
       'Закрепление темы значений по умолчанию для полей класса. Для ссылочных типов это всегда null.',
       8, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Пустая строка ""', false, 'Значение по умолчанию — именно null, что означает отсутствие ссылки на объект.', 'string_default_confusion', 'A'),
        ('null', true, 'Верно. Все ссылочные типы (классы, массивы, интерфейсы) по умолчанию инициализируются как null.', NULL, 'B'),
        ('"default"', false, 'Такого поведения в Java нет.', NULL, 'C'),
        ('Ошибка компиляции: variable message might not have been initialized', false, 'Это правило справедливо для локальных переменных, но не для полей класса.', 'local_vs_field_default', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 8;

-- Вопрос 9 (multiple_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'analytical',
       'В чём ключевое отличие float от double? (Выберите 2)',
       NULL,
       'Знание не только размера, но и следствий из этого: точности и правил написания литералов.',
       9, 1
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('double занимает в 2 раза больше памяти (8 байт против 4).', true, 'Верно, это одно из основных отличий.', NULL, 'A'),
        ('float используется для целых чисел, а double — для дробных.', false, 'Оба типа используются для чисел с плавающей точкой.', NULL, 'B'),
        ('double обеспечивает более высокую точность вычислений (15-16 значащих цифр против 6-7).', true, 'Верно. Точность — ключевое преимущество double.', NULL, 'C'),
        ('Литерал 1.0 по умолчанию является float.', false, 'По умолчанию литералы с точкой — double. Для float нужен суффикс f.', 'literal_default_float_vs_double', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 20 AND t.order_num = 2 AND q.order_num = 9;

-- Вопрос 10 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Заполните пропуск, чтобы код скомпилировался. Это пример неявного, расширяющего преобразования.',
       E'int myInt = 100;\n??? myLong = myInt;',
    'int может быть неявно преобразован в long, так как long "шире".',
       10, 1, 'long'
FROM tests t WHERE t.topic_id = 20 AND t.order_num = 2;