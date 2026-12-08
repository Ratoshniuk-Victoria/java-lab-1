import java.util.Scanner;

public class Task2Var15 {

    public static int[] removeRepeating(int[] a) {
        int n = a.length;
        int[] temp = new int[n];
        int newSize = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count == 1) {
                temp[newSize++] = a[i];
            }
        }

        int[] result = new int[newSize];
        for (int i = 0; i < newSize; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    public static void printByFive(int[] arr) {
        if (arr.length == 0) {
            System.out.println("(Масив порожній — усі елементи повторювалися)");
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "\t");
            if ((i + 1) % 5 == 0 || i == arr.length - 1) {
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Завдання 2 (Варіант 15) ===");
        System.out.print("Введіть розмірність масиву n (1..300): ");
        int n = scanner.nextInt();
        if (n < 1 || n > 300) {
            System.out.println("Помилка: n має бути в межах від 1 до 300.");
            scanner.close();
            return;
        }

        int[] a = new int[n];
        System.out.println("Введіть елементи масиву A:");
        for (int i = 0; i < n; i++) {
            System.out.print("A[" + i + "] = ");
            a[i] = scanner.nextInt();
        }

        System.out.println("\nВихідний масив (по 5 елементів у рядку):");
        printByFive(a);

        int[] compacted = removeRepeating(a);
        System.out.println("\nУщільнений масив без чисел, що повторюються (по 5 елементів у рядку):");
        printByFive(compacted);

        scanner.close();
    }
}