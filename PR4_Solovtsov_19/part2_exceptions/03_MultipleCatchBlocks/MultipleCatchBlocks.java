/**
 * Задание 3. Несколько catch-блоков для разных типов исключений.
 */
public class MultipleCatchBlocks {
    public static void main(String[] args) {
        String value = args.length == 0 ? "abc" : args[0];

        try {
            int number = Integer.parseInt(value);
            System.out.println("Результат: " + (100 / number));
        } catch (NumberFormatException exception) {
            System.out.println("Введённая строка не является целым числом.");
        } catch (ArithmeticException exception) {
            System.out.println("Деление на ноль недопустимо.");
        } catch (Exception exception) {
            System.out.println("Другая ошибка: " + exception.getMessage());
        }
    }
}
