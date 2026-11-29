package block5.prac22.task3;

/**
 * Тестирование надежности и «защиты от дурака».
 */
public class Task3Tester {
    public static void main(String[] args) {
        // тест 1: пустой стек при операции (пример из методички: 1 2 + *)
        try {
            FoolproofCalculator.evaluate("1 2 + *");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        // тест 2: деление на ноль
        try {
            FoolproofCalculator.evaluate("10 0 /");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        // тест 3: не число
        try {
            FoolproofCalculator.evaluate("abc 5 +");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        // тест 4: лишние операнды
        try {
            FoolproofCalculator.evaluate("1 2 3 +");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        // тест 5: корректный ввод
        try {
            double res = FoolproofCalculator.evaluate("10 20 + 2 *");
            System.out.println("результат: " + res);
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
