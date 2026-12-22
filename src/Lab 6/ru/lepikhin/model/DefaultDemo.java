package ru.lepikhin.model;

import ru.lepikhin.annotation.Default;

/**
 * Класс с аннотацией {@link Default} на типе: тип по умолчанию — {@link String}.
 */
@Default(String.class)
public class DefaultDemo {

    private final String name;

    /**
     * @param name имя, обязательное для создания объекта
     */
    public DefaultDemo(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
        this.name = name;
    }

    /**
     * @return имя объекта
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "DefaultDemo{name='" + name + "'}";
    }
}
