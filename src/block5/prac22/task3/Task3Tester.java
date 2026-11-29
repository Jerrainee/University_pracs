package block5.prac22.task3;

public class Task3Tester {
    public static void main(String[] args) {
        try {
            FoolproofCalculator.evaluate("1 2 + *");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        try {
            FoolproofCalculator.evaluate("10 0 /");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        try {
            FoolproofCalculator.evaluate("abc 5 +");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        try {
            FoolproofCalculator.evaluate("1 2 3 +");
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }

        try {
            double res = FoolproofCalculator.evaluate("10 20 + 2 *");
            System.out.println("результат: " + res);
        } catch (Exception e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
