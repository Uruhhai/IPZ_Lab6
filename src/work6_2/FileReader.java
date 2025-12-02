package work6_2;

/**
 * Конкретний рідер, що читає дані з файлу.
 *
 * @author Закліковський Євген
 *
 */

public class FileReader implements DataReader {

    @Override
    public void readData() {
        System.out.println("Читання даних з файлу (метод readData)");
    }
}
