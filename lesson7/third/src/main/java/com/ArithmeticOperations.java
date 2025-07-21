package com;

public class ArithmeticOperations {
    public static int sum(int a, int b) {

        return a + b;
    }

    public static int difference(int a, int b) {

        return a - b;
    }

    public static int multiplication(int a, int b) {

        return a * b;
    }

    public static int division(int a, int b) {
        if (b != 0) {
            return a / b;
        } else {
            throw new ArithmeticException("На ноль делить нельзя.");
        }
    }
}
