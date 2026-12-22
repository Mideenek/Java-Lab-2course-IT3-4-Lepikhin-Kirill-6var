package ru.lepikhin.processor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.lepikhin.annotation.Validate;

/**
 * Обработчик аннотации {@link Validate}: извлекает список типов для проверки
 * и проверяет, что список не пуст.
 */
public final class ValidateHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private ValidateHandler() {
    }

    /**
     * Извлекает классы, указанные в аннотации {@link Validate}.
     *
     * @param type класс, аннотированный {@link Validate}
     * @return список классов для проверки
     * @throws IllegalArgumentException если аннотация отсутствует или массив типов пуст
     */
    public static List<Class<?>> typesOf(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Validate annotation = type.getAnnotation(Validate.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Класс " + type.getSimpleName() + " не аннотирован @Validate");
        }
        Class<?>[] values = annotation.value();
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Список типов в @Validate пуст");
        }
        return new ArrayList<>(Arrays.asList(values));
    }

    /**
     * Возвращает строку со списком классов, указанных в аннотации.
     *
     * @param type класс, аннотированный {@link Validate}
     * @return описание проверяемых типов
     */
    public static String describe(Class<?> type) {
        List<Class<?>> types = typesOf(type);
        List<String> names = new ArrayList<>();
        for (Class<?> item : types) {
            names.add(item.getSimpleName());
        }
        return "Типы для проверки (" + type.getSimpleName() + "): " + names;
    }
}
