package block5.prac23.task4;

public class Task4Tester {
    public static void main(String[] args) {
        ExpressionParser parser = new ExpressionParser();

        TripleExpression expr1 = parser.parse("x * (y - 2)*z + 1");
        int res1 = expr1.evaluate(2, 5, 3);
        System.out.println("результат: " + res1);

        TripleExpression expr2 = parser.parse("1000000*x*x*x*x*x/(x-1)");
        for (int x = 0; x <= 10; x++) {
            try {
                int val = expr2.evaluate(x, 0, 0);
                System.out.println(x + " " + val);
            } catch (ArithmeticException e) {
                System.out.println(x + " " + e.getMessage());
            }
        }
    }
}
