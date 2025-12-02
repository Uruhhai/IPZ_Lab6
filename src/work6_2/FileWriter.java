package work6_2;

/**
 * Конкретний райтер, що записує дані у файл.
 *
 * @author Закліковський Євген
 *
 */
public class FileWriter implements DataWriter {

    @Override
    public void writeData(Object data) {
        System.out.println("Запис у файл (метод writeData), дані: " + data);
    }
}
