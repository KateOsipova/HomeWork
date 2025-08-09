package com;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class FactorialTest {
    @Test
    @DisplayName("Факториал единицы")
    public void testFactorial1() {

        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    @DisplayName("Факториал нуля")
    public void testFactorial0() {

        assertEquals(1, Factorial.factorial(0));
    }

    @DisplayName("Факториал положительного числа")
    @ParameterizedTest
    @CsvSource({
            "5, 120",
            "2, 2",
            "10, 3628800"
    })
    void testFactorialPositive(int input, int expected) {
        assertEquals(expected, Factorial.factorial(input));
    }

    @DisplayName("Факториал отрицательного числа")
    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -2})
    void testFactorialNegative(int input) {
        try {
            Factorial.factorial(input);
        } catch (IllegalArgumentException e) {
            assertEquals("Факториал отрицательного числа не определен", e.getMessage());
        }
    }
}