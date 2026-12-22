package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Хранит два обязательных значения для проверки класса: строку и целое число.
 * Аннотация доступна во время исполнения программы.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Two {

    /**
     * @return строковое значение (не должно быть пустым)
     */
    String first();

    /**
     * @return целочисленное значение (не должно быть отрицательным)
     */
    int second();
}
