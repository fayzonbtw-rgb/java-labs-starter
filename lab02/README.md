# Лабораторная работа 2: Классы и инкапсуляция

Условие: [`assignments/lab02-domain-model.md`](../assignments/lab02-domain-model.md).

Из корня репозитория запустите:

```bash
./mvnw -pl lab02 test
```

Windows PowerShell: `.\\mvnw.cmd -pl lab02 test`.

Основной код размещайте в `src/main/java/edu/course/lab02/`, тесты — в `src/test/java/edu/course/lab02/`. В начале каждого Java-файла укажите `package edu.course.lab02;`.

Модуль независим от остальных лабораторных. Если нужны модели из предыдущей работы, перенесите и при необходимости адаптируйте только нужные классы в этот модуль. Начальная успешная сборка не является выполнением задания: создайте реализацию и собственные тесты по условию.
## Инварианты BankAccount
- Начальный баланс `initialBalance >= 0`.
- Текущий баланс `balance` никогда не бывает отрицательным.
- `deposit(amount)` принимает только `amount > 0`.
- `withdraw(amount)` принимает только `amount > 0` и `amount <= balance`.
- Сеттера для баланса нет.

## Инварианты ProjectTask
- `id` и `title` не равны `null` и не пустые.
- `status` не равен `null` и меняется только через `changeStatus`.
- `estimatedHours > 0`; при увеличении через `addEstimatedHours(hours)` должно выполняться `hours > 0`.
- Сеттеров для полей нет; ввода/вывода в консоль нет.