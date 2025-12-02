package work6_2;

/**
 * Демонстрація роботи патерну Abstract Factory.
 * Показує, що клієнтський код працює лише з DataAccessFactory / DataReader / DataWriter
 * і може бути використаний з будь-яким API (DB, File, WebService)
 * без жодних змін.
 *
 * @author Закліковський Євген
 *
 */

public class Main {

    public static void main(String[] args) {

        System.out.println("=== ТЕСТ 1: Робота через DB API ===");
        testClientCode(new DbDataAccessFactory());

        System.out.println("\n=== ТЕСТ 2: Робота через FILE API ===");
        testClientCode(new FileDataAccessFactory());

        System.out.println("\n=== ТЕСТ 3: Робота через WebService API ===");
        testClientCode(new WebServiceDataAccessFactory());

        System.out.println("\n=== Усі тести завершено ===");
    }

    /**
     * Клієнтський код — працює ТІЛЬКИ з абстракціями.
     * Він не знає, чи працює з БД, файлами чи веб-сервісом.
     * Заміна фабрики — прозора.
     */
    public static void testClientCode(DataAccessFactory factory) {

        System.out.println("Створення рідера та райтера...");
        DataReader reader = factory.createReader();
        DataWriter writer = factory.createWriter();

        System.out.println("\n--- Виклик операцій ---");
        reader.readData();
        writer.writeData("Приклад даних");

        System.out.println("--- Тест завершено ---\n");
    }
}
