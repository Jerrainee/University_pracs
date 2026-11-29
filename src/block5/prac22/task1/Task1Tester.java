package block5.prac22.task1;

/**
 * Тестирование калькулятора обратной польской нотации.
 */
public class Task1Tester {
    public static void main(String[] args) {
        // примеры из таблицы в методичке:
        // 2 3 + = 5
        System.out.println("результат: " + RpnCalculator.evaluate("2 3 +"));

        // (2 * 3) + (4 * 5) = 26
        System.out.println("результат: " + RpnCalculator.evaluate("2 3 * 4 5 * +"));

        // 2 / (3 - (4 + (5 * 6))) = 2 / (3 - 34) = 2 / (-31) ≈ -0.0645
        double res = RpnCalculator.evaluate("2 3 4 5 6 * + - /");
        System.out.printf("результат: %.4f%n", res);
    }
}
