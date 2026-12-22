package ru.lepikhin.model;

import ru.lepikhin.annotation.Validate;

/**
 * Класс с аннотацией {@link Validate}, задающей список типов для проверки.
 */
@Validate({String.class, Integer.class})
public class ValidateDemo {

    private final String label;

    /**
     * @param label метка класса
     */
    public ValidateDemo(String label) {
        if (label == null || label.trim().isEmpty()) {
            throw new IllegalArgumentException("Метка не должна быть пустой");
        }
        this.label = label;
    }

    /**
     * @return метка класса
     */
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "ValidateDemo{label='" + label + "'}";
    }
}
