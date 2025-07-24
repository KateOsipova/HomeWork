package com;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class TriangleTest {
    @Test(description = "Площадь треугольника с положительными основанием и высотой")
    public void testTriangleAreaPositive() {
        assertEquals(Triangle.getTriangleArea(4.0, 2.0), 4.0);
        assertEquals(Triangle.getTriangleArea(1.0, 1.0), 0.5);
        assertEquals(Triangle.getTriangleArea(1.0, 2.0), 1.0);
    }

    @Test(description = "Площадь треугольника с неположительным основанием или высотой")
    public void testTriangleAreaNegative() {
        try {
            Triangle.getTriangleArea(-1.0, 8.0);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
        try {
            Triangle.getTriangleArea(0.0, 8.0);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
        try {
            Triangle.getTriangleArea(5.0, 0.0);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
        try {
            Triangle.getTriangleArea(0.0, -8.0);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
        try {
            Triangle.getTriangleArea(0.0, 0.0);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
    }
}