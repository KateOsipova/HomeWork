package com;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FactorialTest {
    @Test
    @DisplayName("Факториал единицы")
    public void testFactorial1() {
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    @DisplayName("Факториал нуля")
    public void testFactorial0() {
        Assertions.assertEquals(1, Factorial.factorial(0));
    }

    @Test
    @DisplayName("Факториал положительного числа")
    public void testFactorialPositive() {
        assertEquals(120, Factorial.factorial(5));
        assertEquals(2, Factorial.factorial(2));
        assertEquals(3628800, Factorial.factorial(10));
    }

    @Test
    @DisplayName("Факториал отрицательного числа")
    public void testFactorialNegative() {
        try {
            Factorial.factorial(-1);
        } catch (IllegalArgumentException e) {
            assertEquals("Факториал отрицательного числа не определен", e.getMessage());
        }
        try {
            Factorial.factorial(-10);
        } catch (IllegalArgumentException e) {
            assertEquals("Факториал отрицательного числа не определен", e.getMessage());
        }
        try {
            Factorial.factorial(-2);
        } catch (IllegalArgumentException e) {
            assertEquals("Факториал отрицательного числа не определен", e.getMessage());
        }
    }
}