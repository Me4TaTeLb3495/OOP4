import java.util.Scanner;

/**
 * Задание 8. Перенос обработки исключения в getKey.
 * Метод getKey сам обрабатывает некорректный ввод и повторяет запрос.
 */
public class GetKeyExceptionHandling {
    private static String getKey() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Введите непустой ключ: ");
                String key = scanner.nextLine();
                if (key.isBlank()) {
                    throw new IllegalArgumentException("Ключ не может быть пустым");
                }
                return key;
            } catch (IllegalArgumentException exception) {
                System.out.println("Ошибка ввода: " + exception.getMessage());
            }
        }
    }

    private static String getDetails(String key) {
        return "Данные успешно найдены для ключа: " + key;
    }

    public static void main(String[] args) {
        System.out.println(getDetails(getKey()));
    }
}
