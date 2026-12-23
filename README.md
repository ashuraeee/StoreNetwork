# Система управления сетью магазинов

Экзаменационный проект по дисциплине «ООП на языке Java». Тема №8.

Программа хранит магазины и товары, считает цену с наценкой и делает отчёт по сети.

## Технологии

Java 17, Swing, JDBC, MySQL, Maven.

## Структура

- `domain` - сущности, интерфейсы репозиториев
- `application` - use case, сервисы, DTO
- `infrastructure` - работа с базой данных
- `presentation` - контроллеры и окна

## Запуск

1. Выполнить `database.sql` в MySQL Workbench.
2. Указать свой пароль в `src/main/resources/db.properties`.
3. Запустить `com.example.app.Main`.
