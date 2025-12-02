package work6_1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас каталогу — вузлового об'єкта файлової системи.
 * Може містити вкладені файли та каталоги, а також підтримує клонування дерева.
 *
 * @author Закліковський Євген
 *
 */

public class Directory extends AbstractFileSystemObject {

    private List<FileSystemObject> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemObject obj) {
        System.out.println("Додавання '" + obj.getName() + "' до каталогу '" + name + "'");
        children.add(obj);
        obj.setParent(this);
    }

    public void remove(FileSystemObject obj) {
        System.out.println("Видалення '" + obj.getName() + "' із каталогу '" + name + "'");
        children.remove(obj);
        obj.setParent(null);
    }

    public List<FileSystemObject> getChildren() {
        return children;
    }

    @Override
    public int getSize() {
        System.out.println("Обчислення розміру каталогу '" + name + "'");
        int total = 0;
        for (FileSystemObject obj : children)
            total += obj.getSize();
        return total;
    }

    @Override
    public FileSystemObject clone(int depth) {
        System.out.println("Клонування каталогу '" + name + "' з глибиною: " + depth);

        Directory cloneDir = new Directory(this.name);

        if (depth > 0) {
            for (FileSystemObject child : children) {
                cloneDir.add(child.clone(depth - 1));
            }
        }
        return cloneDir;
    }

    @Override
    public void printStructure(String indent) {
        System.out.println(indent + "+ Directory: " + name);
        for (FileSystemObject child : children) {
            child.printStructure(indent + "   ");
        }
    }
}
