package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CompareTest {

    @DisplayName("Сравнение двух целых чисел, a < b")
    @ParameterizedTest
    @CsvSource({"-1,5", "0,5", "-1,0", "-2,-1"})
    public void testCompareNumbersPositive(int a, int b) {
        assertEquals("a < b", Compare.compareNumbers(a, b));
    }

    @DisplayName("Сравнение двух целых чисел, a > b")
    @ParameterizedTest
    @CsvSource({"5,-1", "5,1", "5,0", "0,-1", "-1,-2"})
    public void testCompareNumbersNegative(int a, int b) {
        assertEquals("a > b", Compare.compareNumbers(a, b));
    }

    @DisplayName("Сравнение двух целых чисел, a = b")
    @ParameterizedTest
    @CsvSource({"5,5", "1,1", "0,0", "-1,-1", "-2,-2"})
    public void testCompareNumbersEquals(int a, int b) {
        assertEquals("a = b", Compare.compareNumbers(a, b));
    }

}