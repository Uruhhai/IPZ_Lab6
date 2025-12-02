package work6_2;

/**
 * Конкретна фабрика для роботи з даними через файлову систему.
 * Створює FileReader і FileWriter.
 *
 * @author Закліковський Євген
 *
 */

public class FileDataAccessFactory implements DataAccessFactory {

    @Override
    public DataReader createReader() {
        System.out.println("Створення FileReader");
        return new FileReader();
    }

    @Override
    public DataWriter createWriter() {
        System.out.println("Створення FileWriter");
        return new FileWriter();
    }
}
