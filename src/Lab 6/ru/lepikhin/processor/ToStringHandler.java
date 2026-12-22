package ru.lepikhin.processor;

import java.lang.reflect.Field;
import ru.lepikhin.annotation.Mode;
import ru.lepikhin.annotation.ToString;

/**
 * Обработчик аннотации {@link ToString}: формирует строковое представление объекта,
 * учитывая только поля с режимом {@link Mode#YES} или без аннотации.
 */
public final class ToStringHandler {

    /** Запрещает создание экземпляров класса утилит. */
    private ToStringHandler() {
    }

    /**
     * Формирует строковое представление объекта на основе аннотаций {@link ToString}.
     * Если класс помечен {@code @ToString(Mode.NO)}, скрываются все поля.
     *
     * @param obj объект для представления
     * @return строка вида {@code ИмяКласса{поле1=значение1, поле2=значение2}}
     */
    public static String format(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Объект не должен быть null");
        }
        Class<?> type = obj.getClass();
        ToString classAnnotation = type.getAnnotation(ToString.class);
        if (classAnnotation != null && classAnnotation.value() == Mode.NO) {
            return type.getSimpleName() + "{}";
        }
        StringBuilder result = new StringBuilder(type.getSimpleName()).append('{');
        boolean first = true;
        for (Field field : type.getDeclaredFields()) {
            if (field.isSynthetic()) {
                continue;
            }
            ToString annotation = field.getAnnotation(ToString.class);
            if (annotation != null && annotation.value() == Mode.NO) {
                continue;
            }
            field.setAccessible(true);
            Object value;
            try {
                value = field.get(obj);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Не удалось прочитать поле " + field.getName(), e);
            }
            if (!first) {
                result.append(", ");
            }
            result.append(field.getName()).append('=').append(value);
            first = false;
        }
        return result.append('}').toString();
    }
}
