/**
 * Задание 1. Демонстрация ArithmeticException при делении на ноль.
 */
public class DivisionByZero {
    public static void main(String[] args) {
        try {
            int result = 2 / 0;
            System.out.println(result);
        } catch (ArithmeticException exception) {
            System.out.println("Нельзя делить целое число на ноль.");
            System.out.println("Тип ошибки: " + exception.getClass().getSimpleName());
        }
    }
}
