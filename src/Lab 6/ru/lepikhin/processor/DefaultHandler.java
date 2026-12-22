package ru.lepikhin.processor;

import ru.lepikhin.annotation.Default;

/**
 * Обработчик аннотации {@link Default}: извлекает и выводит имя типа по умолчанию.
 */
public final class DefaultHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private DefaultHandler() {
    }

    /**
     * Возвращает аннотацию {@link Default}, установленную на классе.
     *
     * @param type класс для проверки
     * @return экземпляр аннотации
     * @throws IllegalArgumentException если класс null или аннотация отсутствует
     */
    public static Default annotationOf(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Default annotation = type.getAnnotation(Default.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Класс " + type.getSimpleName() + " не аннотирован @Default");
        }
        return annotation;
    }

    /**
     * Возвращает строку с именем класса по умолчанию.
     *
     * @param type аннотированный класс
     * @return описание типа по умолчанию
     */
    public static String describe(Class<?> type) {
        return "Тип по умолчанию для " + type.getSimpleName() + ": "
                + annotationOf(type).value().getName();
    }
}
