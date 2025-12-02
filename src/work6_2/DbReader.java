package work6_2;

/**
 * Конкретний рідер, що працює з базою даних.
 *
 * @author Закліковський Євген
 *
 */

public class DbReader implements DataReader {

    @Override
    public void readData() {
        System.out.println("Читання даних з БД (метод readData)");
    }
}
