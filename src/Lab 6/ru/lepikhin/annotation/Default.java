package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Задаёт тип по умолчанию для класса или поля.
 * Аннотация доступна во время исполнения программы.
 */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Default {

    /**
     * @return класс, используемый как тип по умолчанию
     */
    Class<?> value();
}
