package com;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CompareTest {
    @Test(description = "Сравнение двух целых чисел")
    public void testCompareNumbersPositive() {
        assertEquals(Compare.compareNumbers(1, 5), "1 меньше 5");
        assertEquals(Compare.compareNumbers(-1, 5), "-1 меньше 5");
        assertEquals(Compare.compareNumbers(0, 5), "0 меньше 5");
        assertEquals(Compare.compareNumbers(-1, 0), "-1 меньше 0");
        assertEquals(Compare.compareNumbers(-2, -1), "-2 меньше -1");
        assertEquals(Compare.compareNumbers(5, 1), "5 больше 1");
        assertEquals(Compare.compareNumbers(5, -1), "5 больше -1");
        assertEquals(Compare.compareNumbers(5, 0), "5 больше 0");
        assertEquals(Compare.compareNumbers(0, -1), "0 больше -1");
        assertEquals(Compare.compareNumbers(-1, -2), "-1 больше -2");
        assertEquals(Compare.compareNumbers(1, 1), "Числа равны.");
        assertEquals(Compare.compareNumbers(-1, -1), "Числа равны.");
        assertEquals(Compare.compareNumbers(0, 0), "Числа равны.");
    }

}