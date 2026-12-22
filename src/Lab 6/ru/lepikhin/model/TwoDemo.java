package ru.lepikhin.model;

import ru.lepikhin.annotation.Two;

/**
 * Класс с корректными значениями аннотации {@link Two}.
 */
@Two(first = "alpha", second = 7)
public class TwoDemo {

    private final String description;

    /**
     * @param description описание экземпляра
     */
    public TwoDemo(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Описание не должно быть пустым");
        }
        this.description = description;
    }

    /**
     * @return описание экземпляра
     */
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "TwoDemo{description='" + description + "'}";
    }
}
