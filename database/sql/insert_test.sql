-- ============================================================
-- СКРИПТ ВСТАВКИ ТЕСТОВ ПО ТЕМЕ 25: "Модификаторы"
-- ============================================================

-- ============================================================
-- ТЕСТ 1: Модификаторы доступа
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (25,
        'Модификаторы доступа',
        'Проверка понимания private, package-private, protected, public и их области видимости.',
        1);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой модификатор доступа в Java используется по умолчанию, если не указан явно?',
       NULL,
       'Отсутствие модификатора означает package-private — доступен только внутри своего пакета.',
       1, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`private`', false, '`private` — самый строгий модификатор, доступ только внутри класса.', 'default_access_modifier', 'A'),
        ('`public`', false, '`public` открывает доступ всем.', 'default_access_modifier', 'B'),
        ('package-private (без модификатора)', true, 'Верно. Если модификатор не указан, класс/метод/поле доступны только внутри своего пакета.', NULL, 'C'),
        ('`protected`', false, '`protected` открывает доступ подклассам, даже в других пакетах.', 'default_access_modifier', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 1;

-- Вопрос 2 (multiple_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'basic',
       'Какие модификаторы доступа разрешают доступ к члену класса из другого класса в том же пакете? (Выберите 3)',
       NULL,
       'Внутри пакета доступны члены с модификаторами `public`, `protected` и package-private (без модификатора). `private` — нет.',
       2, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`private`', false, '`private` виден только внутри своего класса, даже в том же пакете.', 'private_package_access', 'A'),
        ('package-private (без модификатора)', true, 'Верно. Доступен всему пакету.', NULL, 'B'),
        ('`protected`', true, 'Верно. `protected` включает package-private доступ.', NULL, 'C'),
        ('`public`', true, 'Верно. `public` виден всем.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 2;

-- Вопрос 3 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Что произойдёт при компиляции этого кода?',
       E'// Файл: pkg1/Parent.java\npackage pkg1;\npublic class Parent {\n    private int a = 1;\n    int b = 2;\n    protected int c = 3;\n    public int d = 4;\n}\n\n// Файл: pkg2/Child.java\npackage pkg2;\nimport pkg1.Parent;\n\nclass Child extends Parent {\n    void test() {\n        System.out.println(a);\n        System.out.println(b);\n        System.out.println(c);\n        System.out.println(d);\n    }\n}',
    'Поле `a` — private (доступа нет), `b` — package-private (другой пакет, доступа нет), `c` — protected (доступен через наследование), `d` — public (доступен).',
       3, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Ошибка компиляции на строках с `a` и `b`. `c` и `d` выведутся корректно.', true, 'Верно. `a` — private, `b` — package-private (другой пакет). `c` доступен в подклассе, `d` — public.', 'protected_subclass_access', 'A'),
        ('Ошибка компиляции на строке с `a`. `b`, `c`, `d` выведутся корректно.', false, '`b` имеет package-private доступ и не виден из другого пакета, даже в подклассе.', 'package_private_other_package', 'B'),
        ('Все 4 строки скомпилируются и выведут значения.', false, '`a` и `b` не видны из другого пакета.', NULL, 'C'),
        ('Ошибка компиляции на всех строках, так как `Child` в другом пакете.', false, '`c` и `d` доступны.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 3;

-- Вопрос 4 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Можно ли обратиться к `protected` полю объекта из другого пакета, если класс не является подклассом?',
       NULL,
       '`protected` в другом пакете доступен только через наследование, и только внутри кода подкласса.',
       4, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, protected виден всем классам в других пакетах.', false, '`protected` не эквивалентен `public`.', 'protected_vs_public', 'A'),
        ('Нет, protected в другом пакете доступен только подклассам.', true, 'Верно. `protected` = package-private + доступ подклассам.', NULL, 'B'),
        ('Да, если класс находится в подпакете.', false, 'Java не рассматривает подпакеты как часть пакета. `com.example` и `com.example.sub` — разные пакеты.', 'subpackage_access_myth', 'C'),
        ('Нет, protected эквивалентен private.', false, '`protected` шире, чем `private`.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 4;

-- Вопрос 5 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой модификатор доступа самый строгий (наиболее ограничивающий)?',
       NULL,
       '`private` ограничивает доступ только своим классом.',
       5, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`private`', true, 'Верно. Доступен только внутри объявляющего класса.', NULL, 'A'),
        ('package-private', false, 'Доступен всему пакету — шире, чем `private`.', 'private_vs_default', 'B'),
        ('`protected`', false, 'Доступен пакету и подклассам — ещё шире.', NULL, 'C'),
        ('`public`', false, 'Самый открытый модификатор.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 5;

-- Вопрос 6 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Какой модификатор доступа позволяет наследовать член класса в подклассе, находящемся в другом пакете? Заполните пропуск.',
       E'public class Parent {\n    ????? int value = 10;\n}\n\n// В другом пакете:\nclass Child extends Parent {\n    void print() { System.out.println(value); } // OK\n}',
    '`protected` разрешает доступ подклассам, даже если они в другом пакете.',
       6, 1, 'protected'
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

-- Вопрос 7 (sequence, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'basic',
       'Расположите модификаторы доступа по возрастанию видимости: от самого строгого к самому открытому.',
       NULL,
       'Порядок: `private` → package-private → `protected` → `public`.',
       7, 1, 'C, B, D, A'
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) `public`', true, 'Виден всем.', 'A'),
        ('B) package-private', true, 'Виден внутри пакета.', 'B'),
        ('C) `private`', true, 'Виден только внутри класса.', 'C'),
        ('D) `protected`', true, 'Виден внутри пакета и подклассам.', 'D')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 7;

-- Вопрос 8 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Может ли класс верхнего уровня быть `private`?',
       NULL,
       'Топ-уровневый класс может быть только `public` или package-private. `private` и `protected` — только для вложенных классов.',
       8, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, если он находится в отдельном файле.', false, 'Java не разрешает `private` для классов верхнего уровня.', 'top_level_class_modifiers', 'A'),
        ('Нет, класс верхнего уровня может быть только `public` или package-private.', true, 'Верно. `private` и `protected` допустимы только для вложенных классов.', NULL, 'B'),
        ('Да, `private class` допустим.', false, 'Компилятор выдаст ошибку: `modifier private not allowed here`.', 'top_level_class_modifiers', 'C'),
        ('Только если класс объявлен как `static`.', false, '`static` для top-level класса тоже не имеет смысла.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 8;

-- Вопрос 9 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'В каком случае `private` конструктор имеет смысл? (Выберите 2)',
       NULL,
       '`private` конструктор используется в паттернах Singleton, Factory Method и для утилитарных классов.',
       9, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Паттерн Singleton, чтобы контролировать создание экземпляра.', true, 'Верно. Приватный конструктор не даёт создать объект извне.', NULL, 'A'),
        ('Для обычного класса, чтобы его нельзя было наследовать.', false, 'Для запрета наследования используется `final class`, а не `private` конструктор.', 'private_constructor_inheritance', 'B'),
        ('Утилитарный класс, содержащий только статические методы.', true, 'Верно. `private` конструктор предотвращает бессмысленное создание экземпляра.', NULL, 'C'),
        ('Чтобы сделать конструктор доступным только подклассам.', false, '`private` закрывает доступ всем, включая подклассы.', 'private_constructor_subclass', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 9;

-- Вопрос 10 (code_analysis, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'analytical',
       'Скомпилируется ли этот код? Если да, что выведет?',
       E'package pkg1;\npublic class Parent {\n    protected int value = 10;\n}\n\npackage pkg2;\nimport pkg1.Parent;\n\npublic class Main {\n    public static void main(String[] args) {\n        Parent p = new Parent();\n        System.out.println(p.value);\n    }\n}',
    '`protected` поле недоступно через ссылку на объект из класса в другом пакете, если класс не является подклассом. `Main` — не подкласс `Parent`.',
       10, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 1;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Скомпилируется и выведет "10".', false, '`protected` не даёт доступ через ссылку в неподклассе из другого пакета.', 'protected_access_through_reference', 'A'),
        ('Ошибка компиляции: `value` имеет protected доступ в `Parent`.', true, 'Верно. `Main` не подкласс `Parent`, поэтому доступ к `p.value` запрещён.', 'protected_access_through_reference', 'B'),
        ('Ошибка выполнения: `IllegalAccessError`.', false, 'Ошибка обнаруживается на этапе компиляции.', NULL, 'C'),
        ('Скомпилируется, но выведет "0".', false, 'Поле `value` инициализировано значением 10, но доступ запрещён.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 1 AND q.order_num = 10;


-- ============================================================
-- ТЕСТ 2: Non-access модификаторы и комбинации
-- ============================================================
INSERT INTO tests (topic_id, title, description, order_num)
VALUES (25,
        'Non-access модификаторы и комбинации',
        'Проверка понимания static, final, abstract, synchronized, volatile, transient и допустимых комбинаций модификаторов.',
        2);

-- Вопрос 1 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Что означает модификатор `static` для метода?',
       NULL,
       '`static` метод принадлежит классу, а не экземпляру. Его можно вызывать без создания объекта.',
       1, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Метод нельзя переопределить в подклассе.', false, 'Это поведение `final`, а не `static`.', 'static_vs_final', 'A'),
        ('Метод принадлежит классу, а не экземпляру.', true, 'Верно. Вызывается через `ClassName.method()`.', NULL, 'B'),
        ('Метод может обращаться только к статическим полям.', false, 'Это ограничение static-методов, но не определение.', 'static_method_restriction', 'C'),
        ('Метод доступен без модификатора доступа.', false, '`static` не влияет на видимость.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 1;

-- Вопрос 2 (multiple_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'applied',
       'Какие комбинации модификаторов НЕДОПУСТИМЫ в Java? (Выберите 2)',
       NULL,
       '`abstract final` — противоречие (нельзя переопределить абстрактный метод). `volatile final` — поле не может быть одновременно неизменяемым и изменяемым из разных потоков.',
       2, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`public static`', false, 'Допустимо: статическая константа или утилитный метод.', NULL, 'A'),
        ('`abstract final`', true, 'Верно (недопустимо). `abstract` требует переопределения, `final` запрещает.', 'abstract_final_conflict', 'B'),
        ('`private static`', false, 'Допустимо: внутренний статический утилитный метод.', NULL, 'C'),
        ('`volatile final`', true, 'Верно (недопустимо). `final` — значение не меняется, `volatile` — для изменяемых полей.', 'volatile_final_conflict', 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 2;

-- Вопрос 3 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Какой модификатор делает поле не сохраняемым при сериализации?',
       NULL,
       '`transient` указывает JVM игнорировать поле при стандартной сериализации объекта.',
       3, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`volatile`', false, '`volatile` управляет видимостью между потоками, не сериализацией.', 'transient_vs_volatile', 'A'),
        ('`transient`', true, 'Верно. Поле с `transient` не участвует в стандартной сериализации.', NULL, 'B'),
        ('`static`', false, '`static` поля тоже не сериализуются, но по другой причине — они принадлежат классу.', 'transient_vs_static_serialization', 'C'),
        ('`final`', false, '`final` поля сериализуются наравне с обычными.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 3;

-- Вопрос 4 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Скомпилируется ли этот код?',
       E'abstract class Animal {\n    abstract final void sound();\n}',
    '`abstract` и `final` — несовместимые модификаторы. `abstract` требует переопределения, `final` запрещает.',
       4, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, метод должен быть переопределён как `final`.', false, 'Переопределённый метод не может быть `final` для абстрактного предка.', 'abstract_final_method', 'A'),
        ('Да, но метод не может иметь тело.', false, 'Абстрактный метод и так не может иметь тело, но проблема в комбинации `abstract final`.', NULL, 'B'),
        ('Нет, ошибка компиляции: недопустимая комбинация `abstract` и `final`.', true, 'Верно. Компилятор запрещает `abstract final`.', 'abstract_final_method', 'C'),
        ('Нет, потому что класс не может быть `abstract`.', false, 'Класс объявлен корректно. Ошибка именно в методе.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 4;

-- Вопрос 5 (single_choice, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'basic',
       'Может ли `abstract` класс иметь конструктор?',
       NULL,
       'Да, абстрактный класс может иметь конструктор. Он вызывается при создании экземпляра конкретного подкласса через `super()`.',
       5, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Нет, абстрактный класс нельзя инстанцировать, поэтому конструктор бесполезен.', false, 'Конструктор используется для инициализации полей при создании подкласса.', 'abstract_constructor_myth', 'A'),
        ('Да, конструктор вызывается через `super()` из подкласса.', true, 'Верно. Абстрактный класс может инициализировать свои поля через конструктор.', NULL, 'B'),
        ('Да, но конструктор должен быть `private`.', false, 'Конструктор абстрактного класса не может быть `private` (иначе подкласс не сможет его вызвать).', 'abstract_constructor_private', 'C'),
        ('Нет, компилятор запрещает конструкторы в абстрактных классах.', false, 'Компилятор разрешает конструкторы в абстрактных классах.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 5;

-- Вопрос 6 (fill_gap, basic)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'fill_gap', 'basic',
       'Какой модификатор запрещает переопределение метода в подклассах? Заполните пропуск.',
       E'public class Parent {\n    public ????? void doWork() {\n        System.out.println("Working");\n    }\n}',
    '`final` метод нельзя переопределить в подклассе.',
       6, 1, 'final'
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

-- Вопрос 7 (sequence, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points, expected_answer)
SELECT t.id, 'sequence', 'applied',
       'Расставьте шаги в правильном порядке: что происходит при вызове статического метода?',
       NULL,
       'Класс загружается → статический блок → выполняется метод. Объект не создаётся.',
       7, 1, 'B, C, A'
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('A) Выполняется тело статического метода.', true, 'Финальный шаг.', 'A'),
        ('B) Класс загружается ClassLoader''ом (если ещё не загружен).', true, 'Первый шаг при первом обращении к классу.', 'B'),
        ('C) Выполняется статический блок инициализации (если есть).', true, 'Выполняется после загрузки класса, перед вызовом метода.', 'C')
) AS opt(text, is_correct, feedback, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 7;

-- Вопрос 8 (multiple_choice, analytical)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'multiple_choice', 'analytical',
       'Какие утверждения о `static` и `final` в интерфейсах верны? (Выберите 2)',
       NULL,
       'Поля интерфейса всегда `public static final`. Методы `default` не могут быть `final` или `static`.',
       8, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Поля интерфейса по умолчанию `public static final`.', true, 'Верно. Даже без явного указания поля интерфейса — константы.', NULL, 'A'),
        ('`default` метод в интерфейсе можно объявить как `final`.', false, '`default` и `final` несовместимы, так как `default` предполагает возможность переопределения.', 'default_final_interface', 'B'),
        ('В интерфейсе можно объявить `static` метод с телом.', true, 'Верно. Начиная с Java 8, интерфейсы поддерживают `static` методы.', NULL, 'C'),
        ('Абстрактный метод интерфейса можно объявить как `final`.', false, 'Абстрактный метод требует реализации, `final` её запрещает.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 8;

-- Вопрос 9 (single_choice, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'single_choice', 'applied',
       'Какой модификатор указывает, что метод реализован на другом языке программирования (C/C++)?',
       NULL,
       '`native` объявляет метод, реализация которого написана на нативном коде через JNI.',
       9, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('`native`', true, 'Верно. Метод с `native` не имеет тела в Java — реализация в нативной библиотеке.', NULL, 'A'),
        ('`strictfp`', false, '`strictfp` делает вычисления с плавающей точкой строгими (IEEE 754).', 'native_vs_strictfp', 'B'),
        ('`transient`', false, '`transient` управляет сериализацией полей.', NULL, 'C'),
        ('`extern`', false, '`extern` — ключевое слово C/C++, не Java.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 9;

-- Вопрос 10 (code_analysis, applied)
INSERT INTO questions (test_id, type, difficulty, text, code_snippet, explanation, order_num, points)
SELECT t.id, 'code_analysis', 'applied',
       'Можно ли из статического метода обратиться к нестатическому полю класса?',
       E'public class Example {\n    private int value = 10;\n\n    public static void printValue() {\n        System.out.println(value);\n    }\n}',
    'Статический метод принадлежит классу, а не экземпляру. Нестатическое поле требует экземпляр. Без него — ошибка компиляции.',
       10, 1
FROM tests t WHERE t.topic_id = 25 AND t.order_num = 2;

INSERT INTO answer_options (question_id, text, is_correct, feedback, error_type, order_num)
SELECT q.id, opt.text, opt.is_correct, opt.feedback, opt.error_type, opt.order_num
FROM questions q
         JOIN tests t ON q.test_id = t.id
         CROSS JOIN (
    VALUES
        ('Да, статический метод имеет доступ ко всем полям класса.', false, 'Только к статическим полям.', 'static_non_static_access', 'A'),
        ('Да, если поле объявлено как `public`.', false, 'Модификатор доступа не влияет. Проблема в контексте (static vs instance).', NULL, 'B'),
        ('Нет, ошибка компиляции: нельзя обратиться к нестатическому полю из статического контекста.', true, 'Верно. Нужен экземпляр класса, чтобы обратиться к `value`.', 'static_non_static_access', 'C'),
        ('Нет, ошибка выполнения: `NullPointerException`.', false, 'Ошибка обнаруживается при компиляции, а не выполнении.', NULL, 'D')
) AS opt(text, is_correct, feedback, error_type, order_num)
WHERE t.topic_id = 25 AND t.order_num = 2 AND q.order_num = 10;