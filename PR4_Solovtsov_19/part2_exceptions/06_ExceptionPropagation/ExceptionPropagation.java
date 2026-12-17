/**
 * Задание 6. Передача исключения из getDetails в printMessage и его обработка.
 */
public class ExceptionPropagation {
    private static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("Пустой ключ передан в getDetails");
        }
        return "Информация по ключу: " + key;
    }

    private static void printMessage(String key) {
        String message = getDetails(key);
        System.out.println(message);
    }

    public static void main(String[] args) {
        try {
            printMessage(null);
        } catch (NullPointerException exception) {
            System.out.println("Не удалось получить сообщение: " + exception.getMessage());
        }
    }
}
