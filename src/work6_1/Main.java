package work6_1;

/**
 * Демонстрація роботи моделі файлової системи
 * та клонування з різними рівнями глибини.
 *
 * @author Закліковський Євген
 *
 */

public class Main {
    public static void main(String[] args) {

        // Створення дерева
        Directory root = new Directory("Root");

        File readme = new File("readme.txt", 120);
        File config = new File("config.sys", 200);
        root.add(readme);
        root.add(config);

        Directory docs = new Directory("Documents");
        docs.add(new File("report.docx", 500));
        docs.add(new File("table.xlsx", 300));
        root.add(docs);

        Directory images = new Directory("Images");
        images.add(new File("photo1.png", 1500));
        images.add(new File("photo2.jpg", 1100));
        root.add(images);

        System.out.println("\n=== Оригінальна структура ===");
        root.printStructure("");

        // Клонування depth = 0
        FileSystemObject clone0 = root.clone(0);
        System.out.println("\n=== Клон глибина 0 ===");
        clone0.printStructure("");

        // Клонування depth = 1
        FileSystemObject clone1 = root.clone(1);
        System.out.println("\n=== Клон глибина 1 ===");
        clone1.printStructure("");

        // Клонування depth = 5 (глибоке)
        FileSystemObject cloneDeep = root.clone(5);
        System.out.println("\n=== Глибокий клон ===");
        cloneDeep.printStructure("");

        // Демонстрація: зміни в поверхневому клоні впливають на оригінал
        System.out.println("\n=== Додаємо файл у оригінальний Documents ===");
        docs.add(new File("new.txt", 50));

        System.out.println("\n=== Оригінал після змін ===");
        root.printStructure("");

        System.out.println("\n=== Глибокий клон після змін (має бути незмінний) ===");
        cloneDeep.printStructure("");
    }
}
