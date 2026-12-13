public class Task2 {

    static void task2(int[] array) {
        int count = 0;
        boolean increasing = false;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[i - 1]) {
                // Рост есть, но участок ещё не был посчитан.
                if (!increasing) {
                    count++;
                    increasing = true;
                }
            } else {
                // Рост закончился.
                increasing = false;
            }
        }

        System.out.println("Количество возрастающих участков: " + count);
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 2, 8};
        task2(a);
    }
}
