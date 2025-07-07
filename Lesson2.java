public class Lesson2 {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        summ(3, 14);
        numberConsole(9);
        numberBoolean(2004);
        printLine("uuu", 1);
        leapYear(2004);
        changeArr();
        fillArr();
        multiplyArr();
        tableArray();
        arrayLenValue(5, 8);
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 0;
        int b = 0;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 100;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 0;
        int b = 0;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean summ(int a, int b) {
        if ((a + b) >= 10 && (a + b) <= 20) {
            System.out.println(true);
            return true;
        } else {
            System.out.println(false);
            return false;
        }
    }

    public static void numberConsole(int a) {
        if (a >= 0) {
            System.out.println("Положительное число");
        } else {
            System.out.println("Отрицательное число");
        }
    }

    public static boolean numberBoolean(int a) {
        if (a >= 0) {
            System.out.println(false);
            return false;
        } else {
            System.out.println(true);
            return true;
        }
    }

    public static void printLine(String s, int a) {
        for (int i = 1; i <= a; i++) {
            System.out.println(s);
        }
    }

    public static boolean leapYear(int year) {
        if (year > 0) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(true);
                return true;
            } else {
                System.out.println(false);
                return false;
            }
        } else {
            System.out.println("Неверный формат");
            return false;
        }
    }

    public static void changeArr() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("Исходный массив: ");
        for (int i : array) {
            System.out.print(i + " ");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 1) {
                array[i] = 0;
            } else {
                array[i] = 1;
            }
        }
        System.out.println();
        System.out.print("Массив после замены: ");
        for (int i : array) {
            System.out.print(i + " ");
        }
    }

    public static void fillArr() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.println();
        System.out.print("Массив чисел от 1 до 100: ");
        for (int i : array) {
            System.out.print(i + " ");
        }
    }

    public static void multiplyArr() {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.println();
        System.out.print("Исходный массив: ");
        for (int i : array) {
            System.out.print(i + " ");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
        }
        System.out.println();
        System.out.print("Массив после умножения: ");
        for (int i : array) {
            System.out.print(i + " ");
        }
    }

    public static void tableArray() {
        System.out.println();
        int[][] table = new int[8][8];
        for (int i = 0; i < table.length; i++) {
            for (int j = 0; j < table.length; j++) {
                if (i == j) {
                    table[i][j] = 1;
                }
                table[i][table.length - i - 1] = 1;
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void arrayLenValue(int len, int initialValue) {
        int[] array = new int[len];
        System.out.print("Массив длиной len = " + len + ", заполненный initialValue = " + initialValue + ": ");
        for (int i : array) {
            i = initialValue;
            System.out.print(i + " ");
        }
    }
}

