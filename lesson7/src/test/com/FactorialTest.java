package com;

import org.testng.annotations.DataProvider;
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

    @DataProvider
    public Object[][] factorialPositiveData() {
        return new Object[][]{
                {5, 120},
                {2, 2},
                {3, 6}
        };
    }

    @Test(dataProvider = "factorialPositiveData", description = "Факториал положительного числа")
    public void testFactorialPositive(int input, int expected) {
        assertEquals(Factorial.factorial(input), expected);
    }


    @DataProvider
    public Object[][] factorialNegativeData() {
        return new Object[][]{
                {-1},
                {-2},
                {-10}
        };
    }

    @Test(dataProvider = "factorialNegativeData", description = "Факториал отрицательного числа")
    public void testFactorialNegative(int input) {
        try {
            Factorial.factorial(input);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Факториал отрицательного числа не определен");
        }
    }
}