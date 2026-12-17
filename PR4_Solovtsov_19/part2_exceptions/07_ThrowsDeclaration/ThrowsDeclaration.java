import java.util.Scanner;

/**
 * Задание 7. Передача проверяемого исключения через цепочку методов.
 */
public class ThrowsDeclaration {
    private static String readKey() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите ключ (пустая строка вызовет исключение): ");
        return scanner.nextLine();
    }

    private static void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception exception) {
            System.out.println("printDetails перехватил исключение и передаёт его выше.");
            throw exception;
        }
    }

    private static String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Ключ задан пустой строкой");
        }
        return "Сведения для ключа: " + key;
    }

    public static void main(String[] args) {
        try {
            printDetails(readKey());
        } catch (Exception exception) {
            System.out.println("Исключение обработано в main: " + exception.getMessage());
        }
    }
}
