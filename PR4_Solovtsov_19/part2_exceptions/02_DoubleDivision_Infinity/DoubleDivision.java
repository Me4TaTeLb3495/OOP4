/**
 * Задание 2. Замена деления на ноль делением на число с плавающей точкой.
 */
public class DoubleDivision {
    public static void main(String[] args) {
        double result = 2.0 / 0.0;
        System.out.println("Результат вычисления: " + result);
        System.out.println("Для double деление на ноль даёт Infinity, а не ArithmeticException.");
    }
}
