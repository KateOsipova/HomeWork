package com;

import java.text.DecimalFormat;

import static com.Triangle.getTriangleArea;

public class Main {

    public static void main(String[] args) {
        System.out.println("Площадь треугольника: " + new DecimalFormat("#.00").format(getTriangleArea(8, 4.87)));
    }
}
