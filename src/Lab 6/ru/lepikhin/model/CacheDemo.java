package ru.lepikhin.model;

import ru.lepikhin.annotation.Cache;
import ru.lepikhin.processor.CacheHandler;

/**
 * Класс с аннотацией {@link Cache}, задающей несколько кешируемых областей.
 */
@Cache({"users", "orders"})
public class CacheDemo {

    /**
     * @return список кешируемых областей, считанный из аннотации
     */
    public String[] getAreas() {
        return CacheHandler.areas(getClass());
    }

    @Override
    public String toString() {
        return CacheHandler.describe(getClass());
    }
}
