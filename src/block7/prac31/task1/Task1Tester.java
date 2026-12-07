package block7.prac31.task1;

import java.io.File;
import java.util.Scanner;

/**
 * Практическая работа № 31.
 * Тестирование работы 2-3 дерева на примере из методички (PROCS.TXT).
 * Также содержит метод runConsole() для интерактивного выполнения команд L, D n, A n, S, E.
 */
public class Task1Tester {
    public static void main(String[] args) throws Exception {
        TwoThreeTree tree = new TwoThreeTree();

        // Определяем путь к файлу PROCS.TXT независимо от текущей директории запуска
        String path = new File("src/block7/prac31/task1/PROCS.TXT").exists()
                ? "src/block7/prac31/task1/PROCS.TXT"
                : "block7/prac31/task1/PROCS.TXT";

        if (new File(path).exists()) {
            ProcsFileManager.loadIntoTree(path, tree);
        } else {
            // Запасной вариант заполнения данными из примера методички
            tree.insert(new ProcessorRecord(2, "Intel Pentium 4", 2.0, 256, 0.400, 664, 734));
            tree.insert(new ProcessorRecord(5, "Intel Itanium", 0.800, 96, 0.266, 365, 701));
            tree.insert(new ProcessorRecord(6, "AMD Athlon XP", 1.6, 256, 0.266, 701, 634));
            tree.insert(new ProcessorRecord(1, "IBM Power 4", 1.3, 16384, 0.400, 814, 1169));
        }

        // Вариант 1 и Вариант 3 распечатки дерева из методички
        System.out.println("уровни:");
        tree.printLevelsBottomUp();
        System.out.println("обход:");
        tree.printPostOrder();

        // Тест команды A n (добавление новой записи)
        boolean added = tree.insert(new ProcessorRecord(10, "Intel Core", 3.2, 4096, 0.800, 1200, 1100));
        System.out.println("добавлено: " + added);

        // Тест команды D n (удаление записи с балансировкой дерева)
        boolean deleted = tree.delete(5);
        System.out.println("удалено: " + deleted);
        System.out.println("обход:");
        tree.printPostOrder();

        // Для интерактивного режима команд L / D n / A n / S / E можно вызвать:
        // runConsole(tree, path);
    }

    /**
     * Интерактивный обработчик команд L, D n, A n, S, E по заданию методички.
     */
    public static void runConsole(TwoThreeTree tree, String filePath) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            String cmd = parts[0].toUpperCase();

            if (cmd.equals("E")) {
                System.out.println("выход");
                break;
            } else if (cmd.equals("L")) {
                tree.printLevelsBottomUp();
            } else if (cmd.equals("D") && parts.length >= 2) {
                int key = Integer.parseInt(parts[1]);
                if (tree.delete(key)) {
                    System.out.println("удалено");
                } else {
                    System.out.println("нет ключа");
                }
            } else if (cmd.equals("A") && parts.length >= 2) {
                int key = Integer.parseInt(parts[1]);
                if (tree.search(key) != null) {
                    System.out.println("ключ есть");
                } else {
                    System.out.println("введите поля:");
                    String name = scanner.nextLine().trim();
                    double clock = Double.parseDouble(scanner.nextLine().trim());
                    int cache = Integer.parseInt(scanner.nextLine().trim());
                    double bus = Double.parseDouble(scanner.nextLine().trim());
                    int specInt = Integer.parseInt(scanner.nextLine().trim());
                    int specFp = Integer.parseInt(scanner.nextLine().trim());
                    tree.insert(new ProcessorRecord(key, name, clock, cache, bus, specInt, specFp));
                    System.out.println("добавлено");
                }
            } else if (cmd.equals("S")) {
                try {
                    ProcsFileManager.saveFromTree(filePath, tree);
                    System.out.println("сохранено");
                } catch (Exception e) {
                    System.out.println("ошибка");
                }
            }
        }
    }
}
