package block5.prac22.task2;

import java.util.Stack;

/**
 * Практическая работа № 22. Задание 2.
 * Модель (Model) в паттерне MVC для RPN-калькулятора.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Модель отвечает исключительно за хранение данных и бизнес-логику вычислений.
 * Она ничего не знает о графическом представлении (View) и контроллере (Controller).
 */
public class CalculatorModel {

    public double calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("пусто");
        }

        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isOp(token)) {
                if (stack.size() < 2) {
                    throw new IllegalStateException("мало чисел");
                }
                double b = stack.pop();
                double a = stack.pop();
                stack.push(eval(a, b, token));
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

    private boolean isOp(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }

    private double eval(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0.0) throw new ArithmeticException("деление на ноль");
                return a / b;
            default:
                throw new IllegalArgumentException("ошибка");
        }
    }
}
