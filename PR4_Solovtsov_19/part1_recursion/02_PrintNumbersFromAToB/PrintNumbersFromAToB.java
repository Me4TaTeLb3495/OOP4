import java.util.Scanner;

/**
 * Задание 3. Вывести числа от A до B включительно.
 * Направление определяется взаимным расположением границ.
 */
public class PrintNumbersFromAToB {
    private static void printBetween(int value, int finish, int step) {
        System.out.print(value);
        if (value != finish) {
            System.out.print(" ");
            printBetween(value + step, finish, step);
        } else {
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите A и B: ");
        int a = input.nextInt();
        int b = input.nextInt();

        int step = (a <= b) ? 1 : -1;
        printBetween(a, b, step);
    }
}
