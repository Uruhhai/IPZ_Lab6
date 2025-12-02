package work6_2;

/**
 * Фабрика для роботи з даними через WebService API.
 * Додається без зміни клієнтського коду.
 *
 * @author Закліковський Євген
 *
 */

public class WebServiceDataAccessFactory implements DataAccessFactory {

    @Override
    public DataReader createReader() {
        System.out.println("Створення WebServiceReader");
        return new WebServiceReader();
    }

    @Override
    public DataWriter createWriter() {
        System.out.println("Створення WebServiceWriter");
        return new WebServiceWriter();
    }
}
