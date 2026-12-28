
---

## 2. `README.md` для Java-репозитория (`my-ecommerce-project-java`)


# Лабораторная работа №3. Модульные тесты. CI. GitHub Actions (Java)

## Цель
Изучить принципы непрерывной интеграции (CI) и приобрести практические навыки автоматизации тестирования программного обеспечения в экосистеме GitHub посредством инструмента GitHub Actions.

## Ссылка на код
https://github.com/Thallium133/my-ecommerce-project-java

## Стек и окружение
- Java 17 (Temurin)
- JUnit 5.10.2
- JaCoCo 0.8.12
- Maven
- GitHub Actions (CI)

## Структура проекта
- `src/main/java/com/example/shop/Product.java` — класс `Product`.
- `src/main/java/com/example/shop/ShoppingCart.java` — класс `ShoppingCart`.
- `src/test/java/com/example/shop/ProductTest.java` — тесты `Product`.
- `src/test/java/com/example/shop/ShoppingCartTest.java` — тесты `ShoppingCart`.
- `.github/workflows/ci.yml` — Java CI-пайплайн.
- `pom.xml` — зависимости JUnit 5, плагины Surefire и JaCoCo.

## Задание 3. Реализация на Java
- Классы `Product` и `ShoppingCart` с той же логикой, что и в Python-версии:
  - `Product`: поля `id`, `name`, `price`, `stock`, валидация в конструкторе (`IllegalArgumentException`).
  - `ShoppingCart`: `catalog` (`Map<String, Product>`) и `items` (`Map<String, Integer>`); методы `addProduct`, `removeProduct`, `calculateTotal(promoCode)`, `findInCatalog`; поддержка промокодов `SALE10` / `SALE20` / `VIP30`.
- Тесты на JUnit 5 (`ProductTest`, `ShoppingCartTest`).
- Проверка покрытия через `jacoco-maven-plugin` — при покрытии ниже 80% сборка падает (`mvn verify`).

## CI-пайплайн (Java)
Файл `.github/workflows/ci.yml`:
- триггеры: `push` и `pull_request` в `main` / `master`;
- шаги: checkout, установка JDK 17 (`actions/setup-java@v5`), кэширование Maven, запуск `mvn -B verify` (тесты + JaCoCo check).

## Возникшие ошибки и решения
1. **GitHub Actions: `No file matched to [**/pom.xml]`** — файл был ошибочно назван `pow.xml` вместо `pom.xml`. Исправлено переименованием через `git mv pow.xml pom.xml`.
2. **Двойная вложенность папки проекта в CI** — раннер не находил `pom.xml`. Исправлено проверкой `git ls-files` и устранением опечатки в имени файла.
3. **Ошибка OAuth JetBrains при Push** — решено созданием Personal Access Token (classic) с правами `repo` и `workflow` и входом через `Log in with Token`.

## Запуск локально
```bash
mvn test
mvn verify