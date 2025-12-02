package work6_1;

/**
 * Абстрактний клас, що містить спільні поля та методи
 * для файлів і каталогів файлової системи.
 *
 * @author Закліковський Євген
 *
 */

public abstract class AbstractFileSystemObject implements FileSystemObject {

    protected String name;
    protected Directory parent;

    public AbstractFileSystemObject(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Directory getParent() {
        return parent;
    }

    @Override
    public void setParent(Directory parent) {
        this.parent = parent;
    }
}
