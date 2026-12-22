package ru.lepikhin.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.lepikhin.model.EmptyValidateDemo;
import ru.lepikhin.model.ValidateDemo;
import ru.lepikhin.processor.ValidateHandler;

/**
 * Тест задания 2.4 (по варианту 6): проверка механизма валидации классов с @Validate.
 */
public class ValidateTest {

    /**
     * Проверяет, что список типов из аннотации извлекается корректно.
     */
    @Test
    public void extractsAnnotatedTypes() {
        List<Class<?>> types = ValidateHandler.typesOf(ValidateDemo.class);
        assertEquals(2, types.size());
        assertEquals(String.class, types.get(0));
        assertEquals(Integer.class, types.get(1));
        assertTrue(ValidateHandler.describe(ValidateDemo.class).contains("String"));
    }

    /**
     * Проверяет, что пустой массив типов вызывает IllegalArgumentException.
     */
    @Test
    public void emptyTypesThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidateHandler.typesOf(EmptyValidateDemo.class));
    }
}
