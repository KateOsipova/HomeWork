package com;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FactorialTest {
    @Test(description = "Факториал единицы")
    public void testFactorial1() {
        assertEquals(Factorial.factorial(1), 1);
    }

    @Test(description = "Факториал нуля")
    public void testFactorial0() {
        assertEquals(Factorial.factorial(0), 1);
    }

    @Test(description = "Факториал положительного числа")
    public void testFactorialPositive() {
        assertEquals(Factorial.factorial(5), 120);
        assertEquals(Factorial.factorial(2), 2);
        assertEquals(Factorial.factorial(3), 6);
    }

    @Test(description = "Факториал отрицательного числа")
    public void testFactorialNegative() {
        try {
            Factorial.factorial(-1);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Факториал отрицательного числа не определен");
        }
        try {
            Factorial.factorial(-2);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Факториал отрицательного числа не определен");
        }
        try {
            Factorial.factorial(-10);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Факториал отрицательного числа не определен");
        }
    }
}