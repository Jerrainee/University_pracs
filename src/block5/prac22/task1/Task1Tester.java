package block5.prac22.task1;

public class Task1Tester {
    public static void main(String[] args) {
        System.out.println("результат: " + RpnCalculator.evaluate("2 3 +"));

        System.out.println("результат: " + RpnCalculator.evaluate("2 3 * 4 5 * +"));

        double res = RpnCalculator.evaluate("2 3 4 5 6 * + - /");
        System.out.printf("результат: %.4f%n", res);
    }
}
