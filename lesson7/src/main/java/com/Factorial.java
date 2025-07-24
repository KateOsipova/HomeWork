package com;

public class Factorial {
    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else if (n < 0) {
            throw new IllegalArgumentException("Факториал отрицательного числа не определен");
        } else {
            return n * factorial(n - 1);
        }
    }
}
