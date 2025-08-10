package com;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ArithmeticOperationsTest {
    @DataProvider
    public Object[][] sumData() {
        return new Object[][]{
                {1, 1, 2},
                {4, 7, 11},
                {4, 0, 4},
                {0, 0, 0},
                {4, -7, -3},
                {0, -1, -1},
                {-1, -1, -2}
        };
    }

    @Test(dataProvider = "sumData", description = "Сложение двух чисел")
    public void testSumPositive(int a, int b, int expected) {
        assertEquals(ArithmeticOperations.sum(a, b), expected);
    }


    @DataProvider
    public Object[][] differenceData() {
        return new Object[][]{
                {1, 1, 0},
                {4, 7, -3},
                {7, 4, 3},
                {4, 0, 4},
                {0, 0, 0},
                {4, -7, 11},
                {0, -1, 1},
                {-1, -1, 0}
        };
    }

    @Test(dataProvider = "differenceData", description = "Вычитание двух чисел")
    public void testDifferencePositive(int a, int b, int expected) {
        assertEquals(ArithmeticOperations.difference(a, b), expected);
    }

    @DataProvider
    public Object[][] multiplicationData() {
        return new Object[][]{
                {1, 1, 1},
                {4, 7, 28},
                {7, 4, 28},
                {4, 0, 0},
                {0, 4, 0},
                {0, 0, 0},
                {4, -7, -28},
                {-4, 7, -28},
                {0, -1, 0},
                {-1, -1, 1}
        };
    }

    @Test(dataProvider = "multiplicationData", description = "Умножение двух чисел")
    public void testMultiplicationPositive(int a, int b, int expected) {
        assertEquals(ArithmeticOperations.multiplication(a, b), expected);
    }

    @DataProvider
    public Object[][] divisionData() {
        return new Object[][]{
                {1, 1, 1},
                {0, 1, 0},
                {10, 1, 10},
                {10, 2, 5},
                {-10, 1, -10},
                {10, -1, -10},
                {-10, -1, 10},
                {0, -1, 0}
        };
    }

    @Test(dataProvider = "divisionData", description = "Деление двух чисел, кроме деления на 0")
    public void testDivisionPositive(int a, int b, int expected) {
        assertEquals(ArithmeticOperations.division(a, b), expected);
    }

    @DataProvider
    public Object[][] divisionByZeroData() {
        return new Object[][]{
                {1, 0},
                {0, 0},
                {-1, 0}
        };
    }

    @Test(dataProvider = "divisionByZeroData", description = "Деление на 0")
    public void testDivisionNegative(int a, int b) {
        try {
            ArithmeticOperations.division(a, b);
        } catch (ArithmeticException e) {
            assertEquals(e.getMessage(), "На ноль делить нельзя.");
        }
    }
}