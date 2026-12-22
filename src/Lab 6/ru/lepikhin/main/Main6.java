package ru.lepikhin.main;

import java.util.Scanner;
import ru.lepikhin.model.CacheDemo;
import ru.lepikhin.model.DefaultDemo;
import ru.lepikhin.model.EmptyValidateDemo;
import ru.lepikhin.model.InvokeDemo;
import ru.lepikhin.model.ToStringDemo;
import ru.lepikhin.model.TwoDemo;
import ru.lepikhin.model.ValidateDemo;
import ru.lepikhin.processor.CacheHandler;
import ru.lepikhin.processor.DefaultHandler;
import ru.lepikhin.processor.InvokeHandler;
import ru.lepikhin.processor.ToStringHandler;
import ru.lepikhin.processor.TwoHandler;
import ru.lepikhin.processor.ValidateHandler;

/**
 * Главный класс лабораторной работы №6: демонстрирует работу всех аннотаций и обработчиков
 * через консольное меню с проверкой входных данных.
 */
public final class Main6 {

    /** Запрещает создание экземпляров класса утилит. */
    private Main6() {
    }

    /**
     * Точка входа программы. При аргументе {@code all} выполняет все демонстрации
     * без ожидания ввода, иначе запускает интерактивное меню.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        System.out.println("Лабораторная работа №6. Инструментирование кода. Вариант 6");

        if (args.length > 0 && "all".equalsIgnoreCase(args[0])) {
            showAll(null);
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                int choice = parseChoice(scanner.nextLine().trim());
                if (choice < 0) {
                    continue;
                }
                if (choice == 0) {
                    System.out.println("До встречи!");
                    return;
                }
                if (choice == 7) {
                    showAll(scanner);
                    continue;
                }
                switch (choice) {
                    case 1:
                        demoInvoke();
                        break;
                    case 2:
                        demoDefault();
                        break;
                    case 3:
                        demoTostring(scanner);
                        break;
                    case 4:
                        demoValidate();
                        break;
                    case 5:
                        demoTwo();
                        break;
                    case 6:
                        demoCache();
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /** Выводит меню доступных демонстраций. */
    private static void printMenu() {
        System.out.println();
        System.out.println("Выберите задание (0 — выход, 7 — показать всё):");
        System.out.println("  1. @Invoke   — автоматический вызов методов");
        System.out.println("  2. @Default  — тип по умолчанию");
        System.out.println("  3. @ToString — строковое представление объекта");
        System.out.println("  4. @Validate — список типов для проверки");
        System.out.println("  5. @Two      — два значения для проверки");
        System.out.println("  6. @Cache    — кешируемые области");
        System.out.print("Ваш выбор: ");
    }

    /**
     * Проверяет, что введено целое число от 0 до 7.
     *
     * @param input строка ввода
     * @return номер пункта меню или -1 при некорректном вводе
     */
    private static int parseChoice(String input) {
        try {
            int value = Integer.parseInt(input);
            if (value >= 0 && value <= 7) {
                return value;
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести целое число от 0 до 7.");
            return -1;
        }
        System.out.println("Ошибка: пункт меню должен быть от 0 до 7.");
        return -1;
    }

    /**
     * Выполняет все демонстрации подряд.
     *
     * @param scanner сканер для интерактивного ввода или null для демо-значений
     */
    private static void showAll(Scanner scanner) {
        demoInvoke();
        demoDefault();
        demoTostring(scanner);
        demoValidate();
        demoTwo();
        demoCache();
    }

    /** Демонстрирует задачу 1: поиск и автоматический вызов методов с @Invoke. */
    private static void demoInvoke() {
        System.out.println("\n--- Задача 1. @Invoke ---");
        InvokeDemo demo = new InvokeDemo();
        System.out.println("Найдено методов с @Invoke: " + InvokeHandler.findInvokeMethods(InvokeDemo.class).size());
        System.out.println("До вызова: " + demo);
        InvokeHandler.invokeAndPrint(demo);
        System.out.println("После вызова: " + demo);
        demo.regularMethod();
        System.out.println("После обычного метода (не @Invoke): " + demo);
        try {
            InvokeHandler.invokeAll(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка входа: " + e.getMessage());
        }
    }

    /** Демонстрирует задачу 2: извлечение имени типа по умолчанию из @Default. */
    private static void demoDefault() {
        System.out.println("\n--- Задача 2. @Default ---");
        System.out.println("  " + DefaultHandler.describe(DefaultDemo.class));
        System.out.println("  Объект: " + new DefaultDemo("Мария"));
        try {
            new DefaultDemo("");
        } catch (IllegalArgumentException e) {
            System.out.println("  Проверка входа: " + e.getMessage());
        }
    }

    /**
     * Демонстрирует задачу 3: формирование строкового представления с учётом @ToString.
     *
     * @param scanner сканер для ввода данных пользователя или null для демо-значений
     */
    private static void demoTostring(Scanner scanner) {
        System.out.println("\n--- Задача 3. @ToString ---");
        String name;
        String password;
        int age;
        if (scanner == null) {
            name = "Иван";
            password = "секрет";
            age = 21;
        } else {
            System.out.print("Введите имя: ");
            name = scanner.nextLine().trim();
            System.out.print("Введите пароль (будет скрыт): ");
            password = scanner.nextLine();
            age = readAge(scanner);
        }
        ToStringDemo user = new ToStringDemo(name, password, age);
        System.out.println("  toString(): " + user);
        System.out.println("  обработчик: " + ToStringHandler.format(user));
    }

    /**
     * Запрашивает возраст до тех пор, пока не будет введено неотрицательное целое число.
     *
     * @param scanner сканер ввода
     * @return корректный возраст
     */
    private static int readAge(Scanner scanner) {
        while (true) {
            System.out.print("Введите возраст (целое число >= 0): ");
            String input = scanner.nextLine().trim();
            try {
                int age = Integer.parseInt(input);
                if (age >= 0) {
                    return age;
                }
                System.out.println("Ошибка: возраст не может быть отрицательным.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    /** Демонстрирует задачу 4: извлечение типов из @Validate и обработку пустого массива. */
    private static void demoValidate() {
        System.out.println("\n--- Задача 4. @Validate ---");
        System.out.println("  " + ValidateHandler.describe(ValidateDemo.class));
        System.out.println("  Объект: " + new ValidateDemo("проверка типов"));
        try {
            ValidateHandler.typesOf(EmptyValidateDemo.class);
        } catch (IllegalArgumentException e) {
            System.out.println("  Проверка входа: " + e.getMessage());
        }
    }

    /** Демонстрирует задачу 5: чтение свойств @Two. */
    private static void demoTwo() {
        System.out.println("\n--- Задача 5. @Two ---");
        System.out.println("  " + TwoHandler.describe(TwoDemo.class));
        System.out.println("  Объект: " + new TwoDemo("демонстрация"));
    }

    /** Демонстрирует задачу 6: список кешируемых областей из @Cache. */
    private static void demoCache() {
        System.out.println("\n--- Задача 6. @Cache ---");
        System.out.println("  " + CacheHandler.describe(CacheDemo.class));
        System.out.println("  Через объект: " + new CacheDemo());
        System.out.println("  Без аннотации: " + CacheHandler.describe(DefaultDemo.class));
    }
}
