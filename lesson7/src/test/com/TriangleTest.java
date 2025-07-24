package com;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TriangleTest {
    @Test
    @DisplayName("Площадь треугольника с положительными высотой и основанием")
    public void testTriangleAreaPositive() {
        assertEquals(4.0, Triangle.getTriangleArea(4.0, 2.0));
        assertEquals(0.5, Triangle.getTriangleArea(1.0, 1.0));
        assertEquals(9.0, Triangle.getTriangleArea(6.0, 3.0));
    }

    @Test
    @DisplayName("Площадь треугольника с неположительным основанием или высотой")
    public void testTriangleAreaNegative() {
        try {
            Triangle.getTriangleArea(-1.0, 8.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
        try {
            Triangle.getTriangleArea(0.0, 8.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
        try {
            Triangle.getTriangleArea(5.0, 0.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
        try {
            Triangle.getTriangleArea(0.0, -8.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
        try {
            Triangle.getTriangleArea(0.0, 0.0);
        } catch (IllegalArgumentException e) {
            assertEquals("Высота и основание треугольника не могут быть не положительны", e.getMessage());
        }
    }
}