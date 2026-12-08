import java.util.Locale;
import java.util.Scanner;

public class Task1Var5 {

    public static Double calcDoubleToDouble(double x, double y) {
        double denom = x * x + y * y;
        if (denom == 0.0) {
            return null;
        }
        double numerator = Math.pow(x + y, 3) * (x - y);
        return x * y + numerator / denom;
    }

    public static Double calcIntToDouble(int x, int y) {
        long denom = (long) x * x + (long) y * y;
        if (denom == 0) {
            return null;
        }
        double numerator = Math.pow((double) x + y, 3) * ((double) x - y);
        return (double) x * y + numerator / (double) denom;
    }

    public static Integer calcDoubleToInt(double x, double y) {
        Double res = calcDoubleToDouble(x, y);
        if (res == null) {
            return null;
        }
        return (int) Math.round(res);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Завдання 1 (Варіант 5) ===");
        System.out.println("1) Вхід: double, Вихід: double");
        System.out.print("Введіть x (double): ");
        double x1 = scanner.nextDouble();
        System.out.print("Введіть y (double): ");
        double y1 = scanner.nextDouble();
        Double r1 = calcDoubleToDouble(x1, y1);
        System.out.println("Результат 1: " + (r1 != null ? r1 : "Ділення на нуль неможливе"));

        System.out.println("\n2) Вхід: int, Вихід: double");
        System.out.print("Введіть x (int): ");
        int x2 = scanner.nextInt();
        System.out.print("Введіть y (int): ");
        int y2 = scanner.nextInt();
        Double r2 = calcIntToDouble(x2, y2);
        System.out.println("Результат 2: " + (r2 != null ? r2 : "Ділення на нуль неможливе"));

        System.out.println("\n3) Вхід: double, Вихід: int");
        System.out.print("Введіть x (double): ");
        double x3 = scanner.nextDouble();
        System.out.print("Введіть y (double): ");
        double y3 = scanner.nextDouble();
        Integer r3 = calcDoubleToInt(x3, y3);
        System.out.println("Результат 3: " + (r3 != null ? r3 : "Ділення на нуль неможливе"));

        scanner.close();
    }
}