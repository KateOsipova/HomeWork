package com;

public class Triangle {

    public static double getTriangleArea(double a, double h) {
        if (a > 0 && h > 0) {
            return a * h / 2;
        } else {
            throw new IllegalArgumentException("Высота и основание треугольника не могут быть не положительны");
        }
    }
}