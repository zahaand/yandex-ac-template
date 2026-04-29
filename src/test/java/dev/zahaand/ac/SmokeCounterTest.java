package dev.zahaand.ac;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.function.Supplier;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Smoke-tests + примеры всех часто используемых конструкций.
 */
@ExtendWith(MockitoExtension.class)
class SmokeCounterTest {

    // ============ JUnit 5 базовый тест + AssertJ ============
    @Test
    @DisplayName("новый счётчик начинается с 0")
    void newCounterStartsAtZero() {
        SmokeCounter counter = new SmokeCounter();

        assertThat(counter.getValue()).isZero();
    }

    @Test
    @DisplayName("increment увеличивает значение на 1")
    void incrementIncreasesValue() {
        SmokeCounter counter = new SmokeCounter();

        counter.increment();
        counter.increment();
        counter.increment();

        assertThat(counter.getValue()).isEqualTo(3);
    }

    // ============ Параметризованные тесты — частая фича на AC ============
    @ParameterizedTest
    @ValueSource(ints = {1, 5, 100, 1000})
    @DisplayName("после N инкрементов значение равно N")
    void afterNIncrementsValueIsN(int n) {
        SmokeCounter counter = new SmokeCounter();

        for (int i = 0; i < n; i++) {
            counter.increment();
        }

        assertThat(counter.getValue()).isEqualTo(n);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 2",
            "10, 10"
    })
    @DisplayName("CSV-источник для пар (input, expected)")
    void csvParameterizedExample(int increments, int expected) {
        SmokeCounter counter = new SmokeCounter();
        for (int i = 0; i < increments; i++) counter.increment();

        assertThat(counter.getValue()).isEqualTo(expected);
    }

    // ============ AssertJ — продвинутые ассерты ============
    @Test
    @DisplayName("AssertJ для коллекций")
    void assertJCollectionExamples() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        assertThat(numbers)
                .hasSize(5)
                .contains(3)
                .doesNotContain(99)
                .containsExactly(1, 2, 3, 4, 5)
                .allMatch(n -> n > 0);
    }

    @Test
    @DisplayName("AssertJ для исключений — fluent стиль")
    void assertJExceptionExample() {
        Supplier<Integer> divideByZero = () -> 1 / 0;

        assertThatThrownBy(divideByZero::get)
                .isInstanceOf(ArithmeticException.class)
                .hasMessageContaining("zero");
    }

    // ============ Mockito — моки зависимостей ============
    @Nested
    @DisplayName("Примеры использования Mockito")
    class MockitoExamples {

        // Простой пример: интерфейс, который мы будем мокать
        interface Greeter {
            String greet(String name);
        }

        @Mock
        private Greeter greeter;

        @Test
        @DisplayName("when().thenReturn() — задаёт поведение мока")
        void mockReturnsStubbedValue() {
            when(greeter.greet("Andrei"))
                    .thenReturn("Hi, Andrei");

            String result = greeter.greet("Andrei");

            assertThat(result)
                    .isEqualTo("Hi, Andrei");
        }

        @Test
        @DisplayName("verify() — проверяет, что метод был вызван N раз")
        void verifyMethodWasCalled() {
            greeter.greet("A");
            greeter.greet("B");

            verify(greeter, times(2))
                    .greet(anyString());
        }
    }
}
