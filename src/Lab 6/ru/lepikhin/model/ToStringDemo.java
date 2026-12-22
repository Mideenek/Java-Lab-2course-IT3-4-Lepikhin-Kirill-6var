package ru.lepikhin.model;

import ru.lepikhin.annotation.Mode;
import ru.lepikhin.annotation.ToString;
import ru.lepikhin.processor.ToStringHandler;

/**
 * Класс с аннотацией {@link ToString} на типе и скрытым полем {@code @ToString(Mode.NO)}.
 */
@ToString
public class ToStringDemo {

    private final String name;

    @ToString(Mode.NO)
    private final String password;

    private final int age;

    /**
     * @param name     имя (не пустое)
     * @param password пароль (не null, скрывается из строкового представления)
     * @param age      возраст (не отрицательный)
     */
    public ToStringDemo(String name, String password, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
        if (password == null) {
            throw new IllegalArgumentException("Пароль не должен быть null");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не должен быть отрицательным");
        }
        this.name = name;
        this.password = password;
        this.age = age;
    }

    /**
     * @return имя
     */
    public String getName() {
        return name;
    }

    /**
     * @return пароль
     */
    public String getPassword() {
        return password;
    }

    /**
     * @return возраст
     */
    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return ToStringHandler.format(this);
    }
}
