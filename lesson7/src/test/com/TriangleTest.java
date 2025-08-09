package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TriangleTest {

    @DisplayName("Площадь треугольника с положительными высотой и основанием")
    @ParameterizedTest
    @CsvSource({
            "4.0, 2.0, 4.0",
            "1.0, 1.0, 0.5",
            "6.0, 3.0, 9.0"
    })
    void testTriangleAreaPositive(double base, double height, double expected) {
        assertEquals(expected, Triangle.getTriangleArea(base, height));
    }

    @DisplayName("Площадь треугольника с неположительным основанием или высотой")
    @ParameterizedTest
    @CsvSource({
            "-1.0, 8.0",
            "0.0, 8.0",
            "5.0, 0.0",
            "0.0, -8.0",
            "0.0, 0.0"
    })
    void testTriangleAreaNegative(double base, double height) {
        try {
            Triangle.getTriangleArea(base, height);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
    }
}