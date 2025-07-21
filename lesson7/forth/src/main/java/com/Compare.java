package com;

public class Compare {
    public static String compareNumbers(int a, int b) {
        if (a > b) {
            return a + " больше " + b;
        } else if (b > a) {
            return a + " меньше " + b;
        } else {
            return "Числа равны.";
        }
    }
}
