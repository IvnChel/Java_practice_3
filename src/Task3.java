import java.util.Arrays;

public class Task3 {

    static int[] task3(int[] a) {
        int[] b = new int[a.length];
        int sum = 0;

        for (int i = a.length - 1; i >= 0; i--) {
            sum += a[i];
            b[i] = sum;
        }

        return b;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = task3(a);
        System.out.println("A: " + Arrays.toString(a));
        System.out.println("B: " + Arrays.toString(b));
    }
}
