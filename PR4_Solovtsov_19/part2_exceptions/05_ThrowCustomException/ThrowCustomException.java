/**
 * Задание 5. Генерация собственного NullPointerException оператором throw.
 */
public class ThrowCustomException {
    private static void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("Ключ не должен быть null");
        }
        System.out.println("Данные для ключа: " + key);
    }

    public static void main(String[] args) {
        try {
            getDetails(null);
        } catch (NullPointerException exception) {
            System.out.println("Ошибка обработана: " + exception.getMessage());
        }
    }
}
