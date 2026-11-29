package block6.prac28.task3;

/**
 * Практическая работа № 28. Задание 3.
 * Тестирование хеш-таблицы с вещественными ключами.
 */
public class Task3Tester {
    public static void main(String[] args) {
        RealHashTable table = new RealHashTable();

        // добавление записей с ключами Double
        table.put(3.1415, "пи");
        table.put(2.7182, "число эйлера");
        table.put(1.6180, "золотое сечение");
        table.put(1.4142, "корень из двух");

        System.out.println("размер: " + table.size());

        // поиск существующих и несуществующих ключей
        System.out.println("поиск: " + table.get(3.1415));
        System.out.println("поиск: " + table.get(2.7182));
        System.out.println("поиск: " + table.get(9.9999));

        // удаление элемента
        boolean removed = table.remove(1.4142);
        System.out.println("удалено: " + removed);
        System.out.println("проверка: " + table.get(1.4142));
        System.out.println("размер: " + table.size());
    }
}
