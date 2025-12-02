package work6_2;

/**
 * Абстрактний інтерфейс для запису даних у будь-яке джерело.
 * Реалізації можуть працювати через БД, файли чи інші API.
 *
 * @author Закліковський Євген
 *
 */

public interface DataWriter {

    /**
     * Запис даних у джерело.
     * @param data об'єкт даних
     */
    void writeData(Object data);
}
