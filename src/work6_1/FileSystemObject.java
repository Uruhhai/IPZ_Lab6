package work6_1;

/**
 * Базовий інтерфейс для об'єктів файлової системи.
 * Підтримує отримання назви, розміру, посилання на батьківський каталог
 * та клонування з параметром глибини.
 *
 * @author Закліковський Євген
 *
 */

public interface FileSystemObject extends Cloneable {

    String getName();
    int getSize();
    Directory getParent();
    void setParent(Directory parent);

    /**
     * Клонування об'єкта з параметром глибини.
     * @param depth - глибина клонування (0 – тільки поточний об'єкт)
     * @return новий клон
     */
    FileSystemObject clone(int depth);

    /**
     * Вивід структури в консоль з відступами.
     * @param indent рівень відступу
     */
    void printStructure(String indent);
}
