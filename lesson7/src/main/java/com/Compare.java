package com;

public class Compare {
    public static String compareNumbers(int a, int b) {
        if (a > b) {
            return "a > b";
        } else if (b > a) {
            return "a < b";
        } else {
            return "a = b";
        }
    }
}
