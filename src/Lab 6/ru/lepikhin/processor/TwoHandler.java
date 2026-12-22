package ru.lepikhin.processor;

import ru.lepikhin.annotation.Two;

/**
 * Обработчик аннотации {@link Two}: считывает свойства first и second,
 * проверяя их корректность.
 */
public final class TwoHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private TwoHandler() {
    }

    /**
     * Читает и проверяет значения аннотации {@link Two}.
     *
     * @param type класс, аннотированный {@link Two}
     * @return экземпляр аннотации
     * @throws IllegalArgumentException если first пуста или second отрицателен
     */
    public static Two read(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Two annotation = type.getAnnotation(Two.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Класс " + type.getSimpleName() + " не аннотирован @Two");
        }
        if (annotation.first() == null || annotation.first().trim().isEmpty() || annotation.second() < 0) {
            throw new IllegalArgumentException("Некорректные значения @Two: first=\""
                    + annotation.first() + "\", second=" + annotation.second());
        }
        return annotation;
    }

    /**
     * Возвращает строковое описание значений аннотации {@link Two}.
     *
     * @param type класс, аннотированный {@link Two}
     * @return описание значений first и second
     */
    public static String describe(Class<?> type) {
        Two annotation = read(type);
        return "first=\"" + annotation.first() + "\", second=" + annotation.second();
    }
}
