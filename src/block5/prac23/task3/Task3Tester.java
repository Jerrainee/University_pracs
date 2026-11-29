package block5.prac23.task3;

/**
 * Тестирование вычисления выражений.
 */
public class Task3Tester {
    public static void main(String[] args) {
        // Пример из методички: (2 * x) - 3 при x = 5 -> 7
        Expression expr = new Subtract(
                new Multiply(new Const(2), new Variable("x")),
                new Const(3)
        );
        System.out.println("результат: " + expr.evaluate(5));

        // Вычисление x^2 - 2x + 1 при x = 5 (должно быть (5-1)^2 = 16)
        Expression poly = new Add(
                new Subtract(
                        new Multiply(new Variable("x"), new Variable("x")),
                        new Multiply(new Const(2), new Variable("x"))
                ),
                new Const(1)
        );
        System.out.println("многочлен: " + poly.evaluate(5));
    }
}
