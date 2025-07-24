package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompareTest {
    @Test
    @DisplayName("Сравнение двух целых чисел")
    public void testCompareNumbersPositive() {
        assertEquals("1 меньше 5", Compare.compareNumbers(1, 5));
        assertEquals("-1 меньше 5", Compare.compareNumbers(-1, 5));
        assertEquals("0 меньше 5", Compare.compareNumbers(0, 5));
        assertEquals("-1 меньше 0", Compare.compareNumbers(-1, 0));
        assertEquals("-2 меньше -1", Compare.compareNumbers(-2, -1));
        assertEquals("5 больше 1", Compare.compareNumbers(5, 1));
        assertEquals("5 больше -1", Compare.compareNumbers(5, -1));
        assertEquals("5 больше 0", Compare.compareNumbers(5, 0));
        assertEquals("0 больше -1", Compare.compareNumbers(0, -1));
        assertEquals("-1 больше -2", Compare.compareNumbers(-1, -2));
        assertEquals("Числа равны.", Compare.compareNumbers(1, 1));
        assertEquals("Числа равны.", Compare.compareNumbers(-1, -1));
        assertEquals("Числа равны.", Compare.compareNumbers(0, 0));
    }

}