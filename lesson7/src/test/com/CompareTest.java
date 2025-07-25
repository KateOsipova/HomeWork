package com;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CompareTest {
    @DataProvider
    public Object[][] compareALessB() {
        return new Object[][]{
                {1, 5},
                {-1, 5},
                {0, 5},
                {-1, 0},
                {-2, -1},
        };
    }

    @Test(dataProvider = "compareALessB", description = "Сравнение двух целых чисел, a < b")
    public void testCompareNumbersPositive(int a, int b) {
        assertEquals(Compare.compareNumbers(a, b), "a < b");
    }

    @DataProvider
    public Object[][] compareBLessA() {
        return new Object[][]{
                {5, 1},
                {5, -1},
                {5, 0},
                {0, -1},
                {-1, -2},
        };
    }

    @Test(dataProvider = "compareBLessA", description = "Сравнение двух целых чисел, a > b")
    public void testCompareNumbersNegative(int a, int b) {
        assertEquals(Compare.compareNumbers(a, b), "a > b");
    }

    @DataProvider
    public Object[][] compareAEqualsB() {
        return new Object[][]{
                {1, 1},
                {-1, -1},
                {0, 0},
        };
    }

    @Test(dataProvider = "compareAEqualsB", description = "Сравнение двух целых чисел, a = b")
    public void testCompareNumbersEquals(int a, int b) {
        assertEquals(Compare.compareNumbers(a, b), "a = b");
    }
}