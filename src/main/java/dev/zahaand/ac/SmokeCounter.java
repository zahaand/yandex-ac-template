package dev.zahaand.ac;

/**
 * Заглушка для проверки, что проект собирается и тесты запускаются.
 */
public class SmokeCounter {

    private int value;

    public SmokeCounter() {
        this.value = 0;
    }

    public void increment() {
        value++;
    }

    public int getValue() {
        return value;
    }
}
