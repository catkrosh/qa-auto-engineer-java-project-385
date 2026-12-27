# Тестирование канбан-доски с Selenium (Java)

[![hexlet-check](https://github.com/catkrosh/qa-auto-engineer-java-project-385/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/catkrosh/qa-auto-engineer-java-project-385/actions)

Сценарии проверяют базовый функционал канбан-доски

BaseUiTest: открытие базовой страницы, наличие div.RaLogin-card

AuthTest: вход foo/bar, проверка isLoggedIn, выход, проверка !isLoggedIn

UsersTest: список пользователей, поля Email/First name/Last name, размер таблицы 8, создание пользователя → 9, проверка последней записи, редактирование, невалидный email, удаление записи → 8, массовое удаление → пусто

LabelsTest: список меток, поле Name, создание epic, проверка последней записи, редактирование rnd, удаление, массовое удаление → пусто

StatusesTest: список статусов, поля Name/Slug, создание Obsolete/obsolete, проверка, редактирование None/none, удаление, массовое удаление → пусто

TasksTest: карта статусов, создание задачи foo в Draft, фильтры по status, assignee, label, редактирование foo→bar, drag-and-drop bar в To Review, удаление bar

Научитесь проектировать и поддерживать UI-тесты на Java с использованием Selenium WebDriver и JUnit.

Учебный проект Хекслета: https://ru.hexlet.io/programs/qa-auto-engineer-java
Как это должно работать: https://files.hexlet.app/a/p16xy7

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/catkrosh/qa-auto-engineer-java-project-385.git
cd qa-auto-engineer-java-project-385
```

### установить зависимости
```bash
make install
```

### запустить приложение
```bash
make start
```

### запустить тесты 
```bash
APP_BASE_URL=http://localhost:5173 make test
```



---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
