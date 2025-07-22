public class ArrayException {
    public static int checkArray(String[][] arr) throws MyArraySizeException, MyArrayDataException {
        if (arr.length != 4) {
            throw new MyArraySizeException("В массиве не 4 строки.");
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new MyArraySizeException("В массиве не 4 столбца.");
            }
            for (int j = 0; j < arr[i].length; j++) {
                try {
                    sum = sum + Integer.parseInt(arr[i][j]);
                } catch (Exception e) {
                    throw new MyArrayDataException("Неверные данные в ячейке [" + i + "]" + "[" + j + "].");
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        String[][] arr = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "1i", "16"}
        };
        try {
            checkArray(arr);
            System.out.println("Сумма элементов массива = " + checkArray(arr));
        } catch (MyArraySizeException e) {
            System.out.println("Массив размерностью не 4*4. " + e.getMessage());
            e.printStackTrace();
        } catch (MyArrayDataException e) {
            System.out.println("Преобразование не удалось. " + e.getMessage());
            e.printStackTrace();
        }
        int[] array = new int[5];
        try {
            for (int i = 0; i <= array.length; i++) {
                array[i] = i;
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймали исключение " + e);
            e.printStackTrace();
        }
    }
}
