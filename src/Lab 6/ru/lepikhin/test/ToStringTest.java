package ru.lepikhin.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import ru.lepikhin.model.ToStringDemo;
import ru.lepikhin.processor.ToStringHandler;

/**
 * Тест задания 2.1: проверка строкового представления на основе аннотации @ToString.
 */
public class ToStringTest {

    /**
     * Проверяет, что отображаются только поля YES и поля без аннотации, а поле NO скрыто.
     */
    @Test
    public void toStringShowsOnlyAllowedFields() {
        ToStringDemo demo = new ToStringDemo("Иван", "секретныйПароль", 21);
        String result = demo.toString();

        assertTrue(result.contains("name=Иван"), "Поле name должно отображаться");
        assertTrue(result.contains("age=21"), "Поле age без аннотации должно отображаться");
        assertFalse(result.contains("password"), "Поле с @ToString(Mode.NO) не должно попадать в вывод");
        assertFalse(result.contains("секретныйПароль"), "Значение скрытого поля не должно попадать в вывод");
        assertEquals(result, ToStringHandler.format(demo), "toString и обработчик должны совпадать");
    }
}
