package block6.prac27.task1;

public class Task1Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        table.hashtabAdd("яблоко", "фрукт");
        table.hashtabAdd("морковь", "овощ");

        System.out.println("поиск: " + table.hashtabLookup("яблоко"));
        System.out.println("поиск: " + table.hashtabLookup("морковь"));

        boolean deleted = table.hashtabDelete("яблоко");
        System.out.println("удалено: " + deleted);
        System.out.println("поиск: " + table.hashtabLookup("яблоко"));
    }
}
