package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArithmeticOperationsTest {
    @Test
    @DisplayName("Сложение двух чисел")
    public void testSumPositive() {
        assertEquals(2, ArithmeticOperations.sum(1, 1));
        assertEquals(11, ArithmeticOperations.sum(4, 7));
        assertEquals(4, ArithmeticOperations.sum(4, 0));
        assertEquals(0, ArithmeticOperations.sum(0, 0));
        assertEquals(-3, ArithmeticOperations.sum(4, -7));
        assertEquals(-1, ArithmeticOperations.sum(0, -1));
        assertEquals(-2, ArithmeticOperations.sum(-1, -1));
    }

    @Test
    @DisplayName("Вычитание двух чисел")
    public void testDifferencePositive() {
        assertEquals(0, ArithmeticOperations.difference(1, 1));
        assertEquals(-3, ArithmeticOperations.difference(4, 7));
        assertEquals(3, ArithmeticOperations.difference(7, 4));
        assertEquals(4, ArithmeticOperations.difference(4, 0));
        assertEquals(0, ArithmeticOperations.difference(0, 0));
        assertEquals(11, ArithmeticOperations.difference(4, -7));
        assertEquals(1, ArithmeticOperations.difference(0, -1));
        assertEquals(0, ArithmeticOperations.difference(-1, -1));
    }

    @Test
    @DisplayName("Умножение двух чисел")
    public void testMultiplicationPositive() {
        assertEquals(1, ArithmeticOperations.multiplication(1, 1));
        assertEquals(28, ArithmeticOperations.multiplication(4, 7));
        assertEquals(28, ArithmeticOperations.multiplication(7, 4));
        assertEquals(0, ArithmeticOperations.multiplication(4, 0));
        assertEquals(0, ArithmeticOperations.multiplication(0, 4));
        assertEquals(0, ArithmeticOperations.multiplication(0, 0));
        assertEquals(-28, ArithmeticOperations.multiplication(4, -7));
        assertEquals(-28, ArithmeticOperations.multiplication(-4, 7));
        assertEquals(0, ArithmeticOperations.multiplication(0, -1));
        assertEquals(1, ArithmeticOperations.multiplication(-1, -1));
    }

    @Test
    @DisplayName("Деление двух чисел, кроме деления на 0")
    public void testDivisionPositive() {
        assertEquals(1, ArithmeticOperations.division(1, 1));
        assertEquals(0, ArithmeticOperations.division(0, 1));
        assertEquals(10, ArithmeticOperations.division(10, 1));
        assertEquals(5, ArithmeticOperations.division(10, 2));
        assertEquals(-10, ArithmeticOperations.division(-10, 1));
        assertEquals(-10, ArithmeticOperations.division(10, -1));
        assertEquals(10, ArithmeticOperations.division(-10, -1));
        assertEquals(0, ArithmeticOperations.division(0, -1));
    }

    @Test
    @DisplayName("Деление на 0")
    public void testDivisionNegative() {
        try {
            ArithmeticOperations.division(1, 0);
        } catch (ArithmeticException e) {
            assertEquals("На ноль делить нельзя.", e.getMessage());
        }
        try {
            ArithmeticOperations.division(0, 0);
        } catch (ArithmeticException e) {
            assertEquals("На ноль делить нельзя.", e.getMessage());
        }
        try {
            ArithmeticOperations.division(-1, 0);
        } catch (ArithmeticException e) {
            assertEquals("На ноль делить нельзя.", e.getMessage());
        }
    }
}