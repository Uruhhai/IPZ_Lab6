package work6_2;

/**
 * Конкретна фабрика для роботи з даними через API баз даних.
 * Створює об'єкти DbReader і DbWriter.
 *
 * @author Закліковський Євген
 *
 */

public class DbDataAccessFactory implements DataAccessFactory {

    @Override
    public DataReader createReader() {
        System.out.println("Створення DbReader");
        return new DbReader();
    }

    @Override
    public DataWriter createWriter() {
        System.out.println("Створення DbWriter");
        return new DbWriter();
    }
}
