package work6_2;

/**
 * Читання даних з веб-сервісу.
 * Демонстрація можливості масштабування абстрактної фабрики.
 *
 * @author Закліковський Євген
 *
 */

public class WebServiceReader implements DataReader {

    @Override
    public void readData() {
        System.out.println("Читання даних через WebService API");
    }
}
