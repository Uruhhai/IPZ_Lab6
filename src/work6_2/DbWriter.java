package work6_2;

/**
 * Конкретний райтер, що записує дані у базу даних.
 *
 * @author Закліковський Євген
 *
 */

public class DbWriter implements DataWriter {

    @Override
    public void writeData(Object data) {
        System.out.println("Запис у БД (метод writeData), дані: " + data);
    }
}
