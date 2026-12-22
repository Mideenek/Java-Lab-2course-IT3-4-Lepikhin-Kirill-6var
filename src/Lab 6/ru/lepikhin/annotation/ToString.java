package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Управляет включением класса или поля в строковое представление объекта.
 * По умолчанию установлен режим {@link Mode#YES}.
 */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ToString {

    /**
     * @return режим отображения: YES или NO
     */
    Mode value() default Mode.YES;
}
