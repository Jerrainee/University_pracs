package block5.prac22.task1;

import java.util.Stack;

/**
 * Практическая работа № 22. Задание 1.
 * Калькулятор арифметических выражений в обратной польской нотации (RPN / ОПН).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Обратная польская нотация (постфиксная запись) — форма записи выражений,
 * где знак операции следует после своих операндов (например, "2 3 +" вместо "2 + 3").
 * Главное достоинство ОПН — отсутствие необходимости в скобках и однозначный порядок вычислений.
 *
 * Алгоритм вычисления с помощью стека:
 * 1. Выражение читается слева направо по лексемам (токенам).
 * 2. Если лексема — число, оно помещается в стек (push).
 * 3. Если лексема — бинарная операция (+, -, *, /):
 *    - из стека извлекается второй операнд (b = pop()),
 *    - затем первый операнд (a = pop()),
 *    - выполняется операция над ними (a op b),
 *    - результат кладется обратно на вершину стека (push).
 * 4. В конце вычисления на вершине стека остается единственное итоговое число.
 */
public class RpnCalculator {

    /**
     * Вычисляет значение выражения в обратной польской нотации.
     * @param expression строка с выражением, разделенным пробелами (например "2 3 +")
     * @return результат вычисления
     */
    public static double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("пусто");
        }

        Stack<Double> stack = new Stack<>();
        // Разбиваем строку на токены по пробельным символам
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperation(token)) {
                // Если встретили оператор, проверяем наличие двух операндов
                if (stack.size() < 2) {
                    throw new IllegalStateException("мало чисел");
                }
                double b = stack.pop(); // второй операнд
                double a = stack.pop(); // первый операнд
                double result = applyOperation(a, b, token);
                stack.push(result);
            } else {
                // Если не оператор — парсим как вещественное число
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("не число");
                }
            }
        }

        // После всех операций в стеке должен остаться ровно один результат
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
