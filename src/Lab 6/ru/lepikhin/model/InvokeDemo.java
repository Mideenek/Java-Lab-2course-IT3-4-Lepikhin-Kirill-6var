package ru.lepikhin.model;

import ru.lepikhin.annotation.Invoke;

/**
 * Демонстрационный класс с несколькими методами, часть из которых отмечена {@link Invoke}.
 */
public class InvokeDemo {

    private int invocationCount;
    private String lastMessage;

    /** Создаёт экземпляр в начальном состоянии. */
    public InvokeDemo() {
        this.invocationCount = 0;
        this.lastMessage = "ещё не вызывался";
    }

    /**
     * Метод, вызываемый обработчиком автоматически: устанавливает флаг и увеличивает счётчик.
     */
    @Invoke
    public void activate() {
        invocationCount++;
        lastMessage = "activate выполнен";
    }

    /**
     * Ещё один метод с {@link Invoke}, возвращающий текстовый отчёт.
     *
     * @return строка с количеством автоматических вызовов
     */
    @Invoke
    public String report() {
        return "Активаций: " + invocationCount;
    }

    /** Обычный метод без аннотации, который обработчик вызывать не должен. */
    public void regularMethod() {
        lastMessage = "обычный метод выполнен";
    }

    /**
     * @return количество вызовов методов с {@link Invoke}
     */
    public int getInvocationCount() {
        return invocationCount;
    }

    /**
     * @return последнее сообщение о состоянии
     */
    public String getLastMessage() {
        return lastMessage;
    }

    @Override
    public String toString() {
        return "InvokeDemo{invocationCount=" + invocationCount + ", lastMessage='" + lastMessage + "'}";
    }
}
