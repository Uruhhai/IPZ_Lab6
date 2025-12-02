package work6_1;

/**
 * Клас, що представляє файл — листовий об'єкт файлової системи.
 * Містить конкретний розмір та не має вкладених елементів.
 *
 * @author Закліковський Євген
 *
 */

public class File extends AbstractFileSystemObject {

    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public int getSize() {
        // Заглушка бізнес-логіки
        System.out.println("Виклик getSize() для файлу '" + name + "'");
        return size;
    }

    @Override
    public FileSystemObject clone(int depth) {
        System.out.println("Клонування файлу '" + name + "' з глибиною: " + depth);
        return new File(this.name, this.size);
    }

    @Override
    public void printStructure(String indent) {
        System.out.println(indent + "- File: " + name + " (size=" + size + ")");
    }
}
