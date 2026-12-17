import java.util.Scanner;

/**
 * Задание 2. Вывести все числа от 1 до n с помощью рекурсии.
 */
public class PrintNumbersFromOneToN {
    private static void printRange(int current, int limit) {
        if (current > limit) {
            return;
        }
        System.out.print(current);
        if (current < limit) {
            System.out.print(" ");
        }
        printRange(current + 1, limit);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = input.nextInt();

        if (n < 1) {
            System.out.println("n должно быть натуральным числом.");
            return;
        }
        printRange(1, n);
        System.out.println();
    }
}
