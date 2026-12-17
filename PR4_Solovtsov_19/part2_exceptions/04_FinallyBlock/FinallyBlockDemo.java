/**
 * Задание 4. Блок finally выполняется независимо от результата try/catch.
 */
public class FinallyBlockDemo {
    public static void main(String[] args) {
        try {
            int divisor = 0;
            System.out.println("Частное: " + (24 / divisor));
        } catch (ArithmeticException exception) {
            System.out.println("Перехвачено исключение: делитель равен нулю.");
        } finally {
            System.out.println("Блок finally: завершение операции.");
        }
    }
}
