public class Task4 {

    static void task4(int[][] a) {
        int n = a.length;

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        while (top <= bottom && left <= right) {
            // 1. Вниз по левому столбцу.
            for (int i = top; i <= bottom; i++) {
                System.out.print(a[i][left] + " ");
            }
            left++;

            // 2. Вправо по нижней строке.
            for (int j = left; j <= right; j++) {
                System.out.print(a[bottom][j] + " ");
            }
            bottom--;

            // 3. Вверх по правому столбцу, если он ещё остался.
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(a[i][right] + " ");
                }
                right--;
            }

            // 4. Влево по верхней строке, если она ещё осталась.
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    System.out.print(a[top][j] + " ");
                }
                top++;
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        task4(a);
    }
}
