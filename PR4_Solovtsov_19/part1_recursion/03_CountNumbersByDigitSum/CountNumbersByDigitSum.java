import java.util.Scanner;

/**
 * Задание 4. Подсчёт k-значных чисел с заданной суммой цифр.
 * Первая цифра выбирается от 1 до 9, остальные — от 0 до 9.
 */
public class CountNumbersByDigitSum {
    private static long countNumbers(int digitsLeft, int sumLeft) {
        if (digitsLeft == 0) {
            return sumLeft == 0 ? 1 : 0;
        }
        if (sumLeft < 0 || sumLeft > digitsLeft * 9) {
            return 0;
        }

        long count = 0;
        int firstDigit = (digitsLeft == totalDigits) ? 1 : 0;
        for (int digit = firstDigit; digit <= 9 && digit <= sumLeft; digit++) {
            count += countNumbers(digitsLeft - 1, sumLeft - digit);
        }
        return count;
    }

    private static int totalDigits;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите количество цифр k и сумму s: ");
        totalDigits = input.nextInt();
        int targetSum = input.nextInt();

        if (totalDigits <= 0 || targetSum < 0) {
            System.out.println("k должно быть положительным, s — неотрицательным.");
            return;
        }
        System.out.println(countNumbers(totalDigits, targetSum));
    }
}
