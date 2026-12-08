import java.util.Locale;
import java.util.Scanner;

public class Task3Var15 {

    public static double[] buildVectorY(double[][] x) {
        int n = x.length;
        double[] y = new double[n];

        for (int i = 0; i < n; i++) {
            int firstNegIdx = -1;
            for (int j = 0; j < x[i].length; j++) {
                if (x[i][j] < 0) {
                    firstNegIdx = j;
                    break;
                }
            }

            if (firstNegIdx == -1) {
                y[i] = -1.0;
            } else {
                double sumAbs = 0.0;
                for (int j = firstNegIdx; j < x[i].length; j++) {
                    sumAbs += Math.abs(x[i][j]);
                }
                y[i] = sumAbs;
            }
        }
        return y;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Завдання 3 (Варіант 15) ===");
        System.out.print("Введіть розмірність матриці n (1..15): ");
        int n = scanner.nextInt();
        if (n < 1 || n > 15) {
            System.out.println("Помилка: n має бути в межах від 1 до 15.");
            scanner.close();
            return;
        }

        double[][] x = new double[n][n];
        System.out.println("Введіть елементи матриці X (" + n + "x" + n + "):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("X[" + i + "][" + j + "] = ");
                x[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\nМатриця X:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%8.2f", x[i][j]);
            }
            System.out.println();
        }

        double[] y = buildVectorY(x);
        System.out.println("\nВектор Y:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Y[%d] = %.2f%n", i, y[i]);
        }

        scanner.close();
    }
}