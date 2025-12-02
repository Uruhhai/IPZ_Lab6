package work6_2;

/**
 * Абстрактна фабрика для створення інструментів доступу до даних.
 * Дозволяє клієнту працювати з різними API (DB, File, WebService)
 * без прив'язки до конкретних реалізацій.
 *
 * @author Закліковський Євген
 *
 */

public interface DataAccessFactory {

    DataReader createReader();

    DataWriter createWriter();
}
