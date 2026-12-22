package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Отмечает метод, который должен быть вызван автоматически обработчиком через Reflection API.
 * Аннотация доступна во время исполнения программы и не имеет свойств.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Invoke {
}
