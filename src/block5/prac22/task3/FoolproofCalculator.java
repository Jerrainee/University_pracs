package block5.prac22.task3;

/**
 * Практическая работа № 22. Задание 3.
 * Калькулятор с комплексной обработкой некорректных входных данных.
 */
public class FoolproofCalculator {

    public static double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("пустое выражение");
        }

        FoolproofStack stack = new FoolproofStack(64);
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                if (stack.size() < 2) {
                    throw new IllegalStateException("невозможно выполнить pop для пустого стека");
                }
                double b = stack.pop();
                double a = stack.pop();

                if (token.equals("/") && b == 0.0) {
                    throw new ArithmeticException("деление на ноль");
                }

                double res = 0;
                switch (token) {
                    case "+": res = a + b; break;
                    case "-": res = a - b; break;
                    case "*": res = a * b; break;
                    case "/": res = a / b; break;
                }
                stack.push(res);
            } else {
                try {
                    double val = Double.parseDouble(token);
                    stack.push(val);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("некорректный символ");
                }
            }
        }

        if (stack.size() > 1) {
            throw new IllegalStateException("лишние операнды");
        }

        return stack.pop();
    }
}
