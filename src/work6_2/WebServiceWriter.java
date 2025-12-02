package work6_2;

/**
 * Запис даних у веб-сервіс.
 *
 * @author Закліковський Євген
 *
 */

public class WebServiceWriter implements DataWriter {

    @Override
    public void writeData(Object data) {
        System.out.println("Запис через WebService API, дані: " + data);
    }
}
