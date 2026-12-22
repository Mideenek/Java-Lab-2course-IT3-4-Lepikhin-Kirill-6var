package ru.lepikhin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Задаёт именованные области кеширования для класса.
 * По умолчанию список областей пуст.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Cache {

    /**
     * @return массив имён кешируемых областей
     */
    String[] value() default {};
}
