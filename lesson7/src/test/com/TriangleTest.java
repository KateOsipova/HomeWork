package com;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class TriangleTest {
    @DataProvider
    public Object[][] triangleAreaPositiveData() {
        return new Object[][]{
                {4.0, 2.0, 4.0},
                {1.0, 1.0, 0.5},
                {1.0, 2.0, 1.0}
        };
    }

    @Test(dataProvider = "triangleAreaPositiveData", description = "Площадь треугольника с положительными основанием и высотой")
    public void testTriangleAreaPositive(double base, double height, double expectedArea) {
        assertEquals(Triangle.getTriangleArea(base, height), expectedArea);
    }

    @DataProvider
    public Object[][] triangleAreaNegativeData() {
        return new Object[][]{
                {-1.0, 8.0},
                {0.0, 8.0},
                {5.0, 0.0},
                {0.0, -8.0},
                {0.0, 0.0}
        };
    }

    @Test(dataProvider = "triangleAreaNegativeData", description = "Площадь треугольника с неположительным основанием или высотой")
    public void testTriangleAreaNegative(double base, double height) {
        try {
            Triangle.getTriangleArea(base, height);
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Высота и основание треугольника не могут быть не положительны");
        }
    }
}