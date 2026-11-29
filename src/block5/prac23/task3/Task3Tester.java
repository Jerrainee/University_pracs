package block5.prac23.task3;

public class Task3Tester {
    public static void main(String[] args) {
        Expression expr = new Subtract(
                new Multiply(new Const(2), new Variable("x")),
                new Const(3)
        );
        System.out.println("результат: " + expr.evaluate(5));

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
