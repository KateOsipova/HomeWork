package com;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ArithmeticOperationsTest {
    @Test(description = "Сложение двух чисел")
    public void testSumPositive() {
        assertEquals(ArithmeticOperations.sum(1, 1), 2);
        assertEquals(ArithmeticOperations.sum(4, 7), 11);
        assertEquals(ArithmeticOperations.sum(4, 0), 4);
        assertEquals(ArithmeticOperations.sum(0, 0), 0);
        assertEquals(ArithmeticOperations.sum(4, -7), -3);
        assertEquals(ArithmeticOperations.sum(0, -1), -1);
        assertEquals(ArithmeticOperations.sum(-1, -1), -2);
    }

    @Test(description = "Вычитание двух чисел")
    public void testDifferencePositive() {
        assertEquals(ArithmeticOperations.difference(1, 1), 0);
        assertEquals(ArithmeticOperations.difference(4, 7), -3);
        assertEquals(ArithmeticOperations.difference(7, 4), 3);
        assertEquals(ArithmeticOperations.difference(4, 0), 4);
        assertEquals(ArithmeticOperations.difference(0, 0), 0);
        assertEquals(ArithmeticOperations.difference(4, -7), 11);
        assertEquals(ArithmeticOperations.difference(0, -1), 1);
        assertEquals(ArithmeticOperations.difference(-1, -1), 0);
    }

    @Test(description = "Умножение двух чисел")
    public void testMultiplicationPositive() {
        assertEquals(ArithmeticOperations.multiplication(1, 1), 1);
        assertEquals(ArithmeticOperations.multiplication(4, 7), 28);
        assertEquals(ArithmeticOperations.multiplication(7, 4), 28);
        assertEquals(ArithmeticOperations.multiplication(4, 0), 0);
        assertEquals(ArithmeticOperations.multiplication(0, 4), 0);
        assertEquals(ArithmeticOperations.multiplication(0, 0), 0);
        assertEquals(ArithmeticOperations.multiplication(4, -7), -28);
        assertEquals(ArithmeticOperations.multiplication(-4, 7), -28);
        assertEquals(ArithmeticOperations.multiplication(0, -1), 0);
        assertEquals(ArithmeticOperations.multiplication(-1, -1), 1);
    }

    @Test(description = "Деление двух чисел, кроме деления на 0")
    public void testDivisionPositive() {
        assertEquals(ArithmeticOperations.division(1, 1), 1);
        assertEquals(ArithmeticOperations.division(0, 1), 0);
        assertEquals(ArithmeticOperations.division(10, 1), 10);
        assertEquals(ArithmeticOperations.division(10, 2), 5);
        assertEquals(ArithmeticOperations.division(-10, 1), -10);
        assertEquals(ArithmeticOperations.division(10, -1), -10);
        assertEquals(ArithmeticOperations.division(-10, -1), 10);
        assertEquals(ArithmeticOperations.division(0, -1), 0);
    }

    @Test(description = "Деление на 0")
    public void testDivisionNegative() {
        try {
            ArithmeticOperations.division(1, 0);
        } catch (ArithmeticException e) {
            assertEquals(e.getMessage(), "На ноль делить нельзя.");
        }
        try {
            ArithmeticOperations.division(0, 0);
        } catch (ArithmeticException e) {
            assertEquals(e.getMessage(), "На ноль делить нельзя.");
        }
        try {
            ArithmeticOperations.division(-1, 0);
        } catch (ArithmeticException e) {
            assertEquals(e.getMessage(), "На ноль делить нельзя.");
        }
    }
}