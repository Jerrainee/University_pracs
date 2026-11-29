package block5.prac22.task1;

import java.util.Stack;

public class RpnCalculator {

    public static double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("пусто");
        }

        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperation(token)) {
                if (stack.size() < 2) {
                    throw new IllegalStateException("мало чисел");
                }
                double b = stack.pop(); // второй операнд
                double a = stack.pop(); // первый операнд
                double result = applyOperation(a, b, token);
                stack.push(result);
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("не число");
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalStateException("лишние числа");
        }

        return stack.pop();
    }

    private static boolean isOperation(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static double applyOperation(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0.0) {
                    throw new ArithmeticException("деление на ноль");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("неизвестная операция");
        }
    }
}
