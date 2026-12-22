package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Задаёт список типов для проверки класса или другой аннотации.
 * Аннотация доступна во время исполнения программы.
 */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Validate {

    /**
     * @return массив классов, указанных для проверки
     */
    Class<?>[] value();
}
