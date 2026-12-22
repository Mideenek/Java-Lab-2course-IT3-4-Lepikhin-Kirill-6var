package ru.lepikhin.processor;

import java.util.Arrays;
import ru.lepikhin.annotation.Cache;

/**
 * Обработчик аннотации {@link Cache}: выводит список всех кешируемых областей
 * или сообщение о том, что список пуст.
 */
public final class CacheHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private CacheHandler() {
    }

    /**
     * Возвращает массив имён кешируемых областей (пустой массив, если областей нет).
     *
     * @param type класс для проверки
     * @return массив имён областей
     * @throws IllegalArgumentException если класс null
     */
    public static String[] areas(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Cache annotation = type.getAnnotation(Cache.class);
        return annotation == null ? new String[0] : annotation.value();
    }

    /**
     * Возвращает список кешируемых областей или сообщение о пустом списке.
     *
     * @param type класс для проверки
     * @return описание областей кеширования
     */
    public static String describe(Class<?> type) {
        String[] areas = areas(type);
        if (areas.length == 0) {
            return "Список кешируемых областей пуст";
        }
        return "Кешируемые области: " + Arrays.toString(areas);
    }
}
