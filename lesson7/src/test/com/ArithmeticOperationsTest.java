package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArithmeticOperationsTest {

    @DisplayName("Сложение двух чисел")
    @ParameterizedTest
    @CsvSource({
            "1, 1, 2",
            "4, 7, 11",
            "4, 0, 4",
            "0, 0, 0",
            "4, -7, -3",
            "0, -1, -1",
            "-1, -1, -2"
    })
    void testSumPositive(int a, int b, int expected) {
        assertEquals(expected, ArithmeticOperations.sum(a, b));
    }
    @DisplayName("Вычитание двух чисел")
    @ParameterizedTest
    @CsvSource({
            "1, 1, 0",
            "4, 7, -3",
            "7, 4, 3",
            "4, 0, 4",
            "0, 0, 0",
            "4, -7, 11",
            "0, -1, 1",
            "-1, -1, 0"
    })
    void testDifferencePositive(int a, int b, int expected) {
        assertEquals(expected, ArithmeticOperations.difference(a, b));
    }

    @DisplayName("Умножение двух чисел")
    @ParameterizedTest
    @CsvSource({
            "1, 1, 1",
            "4, 7, 28",
            "7, 4, 28",
            "4, 0, 0",
            "0, 4, 0",
            "0, 0, 0",
            "4, -7, -28",
            "-4, 7, -28",
            "0, -1, 0",
            "-1, -1, 1"
    })
    void testMultiplicationPositive(int a, int b, int expected) {
        assertEquals(expected, ArithmeticOperations.multiplication(a, b));
    }

    @DisplayName("Деление двух чисел, кроме деления на 0")
    @ParameterizedTest
    @CsvSource({
            "1, 1, 1",
            "0, 1, 0",
            "10, 1, 10",
            "10, 2, 5",
            "-10, 1, -10",
            "10, -1, -10",
            "-10, -1, 10",
            "0, -1, 0"
    })
    void testDivisionPositive(int a, int b, int expected) {
        assertEquals(expected, ArithmeticOperations.division(a, b));
    }

    @DisplayName("Деление на 0")
    @ParameterizedTest
    @ValueSource(ints = {1, 0, -1})
    void testDivisionNegative(int numerator) {
        try {
            ArithmeticOperations.division(numerator, 0);
        } catch (ArithmeticException e) {
            assertEquals("На ноль делить нельзя.", e.getMessage());
        }
    }
}