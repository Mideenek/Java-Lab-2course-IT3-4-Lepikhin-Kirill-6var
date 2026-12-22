package ru.lepikhin.processor;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ru.lepikhin.annotation.Invoke;

/**
 * Обработчик аннотации {@link Invoke}: ищет отмеченные методы через Reflection API
 * и вызывает их автоматически.
 */
public final class InvokeHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private InvokeHandler() {
    }

    /**
     * Возвращает все методы класса, отмеченные аннотацией {@link Invoke}.
     *
     * @param type класс для обхода объявленных методов
     * @return список найденных методов
     */
    public static List<Method> findInvokeMethods(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        List<Method> methods = new ArrayList<>();
        for (Method method : type.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Invoke.class)) {
                methods.add(method);
            }
        }
        methods.sort(Comparator.comparing(Method::getName));
        return methods;
    }

    /**
     * Находит и вызывает все методы объекта, отмеченные {@link Invoke}.
     *
     * @param target объект, методы которого нужно вызвать
     * @return список отчётов о выполненных вызовах
     */
    public static List<String> invokeAll(Object target) {
        if (target == null) {
            throw new IllegalArgumentException("Объект не должен быть null");
        }
        List<String> reports = new ArrayList<>();
        for (Method method : findInvokeMethods(target.getClass())) {
            method.setAccessible(true);
            try {
                Object result = method.invoke(target);
                reports.add(method.getName() + "() -> " + (result == null ? "(void)" : result));
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Нет доступа к методу " + method.getName(), e);
            } catch (InvocationTargetException e) {
                throw new IllegalStateException("Метод " + method.getName() + " завершился исключением", e.getCause());
            }
        }
        return reports;
    }

    /**
     * Вызывает все методы с {@link Invoke} и выводит отчёт в стандартный поток вывода.
     *
     * @param target объект, методы которого нужно вызвать
     * @return количество автоматически вызванных методов
     */
    public static int invokeAndPrint(Object target) {
        List<String> reports = invokeAll(target);
        for (String report : reports) {
            System.out.println("  " + report);
        }
        if (reports.isEmpty()) {
            System.out.println("  Методы с @Invoke не найдены");
        }
        return reports.size();
    }
}
