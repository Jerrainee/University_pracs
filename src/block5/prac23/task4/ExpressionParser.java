package block5.prac23.task4;

/**
 * Практическая работа № 23. Задание 4.
 * Парсер выражений методом рекурсивного спуска.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Метод рекурсивного спуска разбирает грамматику выражения за линейное время:
 * 1. Сложение / вычитание (низший приоритет бинарных операций)
 * 2. Умножение / деление (средний приоритет)
 * 3. Унарный минус / скобки / числа / переменные (высший приоритет)
 *
 * При вычислении используются методы Math.*Exact для выявления переполнения 32-битного int.
 */
public class ExpressionParser {

    private String text;
    private int pos;

    public TripleExpression parse(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("пустое выражение");
        }
        this.text = expression;
        this.pos = 0;
        TripleExpression result = parseAddSubtract();
        skipWhitespace();
        return result;
    }

    private TripleExpression parseAddSubtract() {
        TripleExpression current = parseMultiplyDivide();
        while (true) {
            skipWhitespace();
            if (pos < text.length() && (text.charAt(pos) == '+' || text.charAt(pos) == '-')) {
                char op = text.charAt(pos++);
                TripleExpression right = parseMultiplyDivide();
                final TripleExpression leftExpr = current;
                final TripleExpression rightExpr = right;
                if (op == '+') {
                    current = (x, y, z) -> Math.addExact(leftExpr.evaluate(x, y, z), rightExpr.evaluate(x, y, z));
                } else {
                    current = (x, y, z) -> Math.subtractExact(leftExpr.evaluate(x, y, z), rightExpr.evaluate(x, y, z));
                }
            } else {
                break;
            }
        }
        return current;
    }

    private TripleExpression parseMultiplyDivide() {
        TripleExpression current = parseUnary();
        while (true) {
            skipWhitespace();
            if (pos < text.length() && (text.charAt(pos) == '*' || text.charAt(pos) == '/')) {
                char op = text.charAt(pos++);
                TripleExpression right = parseUnary();
                final TripleExpression leftExpr = current;
                final TripleExpression rightExpr = right;
                if (op == '*') {
                    current = (x, y, z) -> Math.multiplyExact(leftExpr.evaluate(x, y, z), rightExpr.evaluate(x, y, z));
                } else {
                    current = (x, y, z) -> {
                        int b = rightExpr.evaluate(x, y, z);
                        if (b == 0) {
                            throw new ArithmeticException("division by zero");
                        }
                        int a = leftExpr.evaluate(x, y, z);
                        if (a == Integer.MIN_VALUE && b == -1) {
                            throw new ArithmeticException("overflow");
                        }
                        return a / b;
                    };
                }
            } else {
                break;
            }
        }
        return current;
    }

    private TripleExpression parseUnary() {
        skipWhitespace();
        if (pos < text.length() && text.charAt(pos) == '-') {
            pos++;
            skipWhitespace();
            // если за минусом идет число (например -5)
            if (pos < text.length() && Character.isDigit(text.charAt(pos))) {
                return parseNumber(true);
            }
            TripleExpression sub = parseUnary();
            return (x, y, z) -> Math.negateExact(sub.evaluate(x, y, z));
        }

        if (pos < text.length() && text.charAt(pos) == '+') {
            pos++;
            return parseUnary();
        }

        if (pos < text.length() && text.charAt(pos) == '(') {
            pos++; // пропускаем '('
            TripleExpression expr = parseAddSubtract();
            skipWhitespace();
            if (pos < text.length() && text.charAt(pos) == ')') {
                pos++; // пропускаем ')'
            }
            return expr;
        }

        if (pos < text.length() && Character.isDigit(text.charAt(pos))) {
            return parseNumber(false);
        }

        if (pos < text.length()) {
            char var = text.charAt(pos);
            if (var == 'x' || var == 'y' || var == 'z') {
                pos++;
                return (x, y, z) -> {
                    if (var == 'x') return x;
                    if (var == 'y') return y;
                    return z;
                };
            }
        }

        throw new IllegalArgumentException("ошибка парсинга на позиции " + pos);
    }

    private TripleExpression parseNumber(boolean negative) {
        int start = pos;
        while (pos < text.length() && Character.isDigit(text.charAt(pos))) {
            pos++;
        }
        String s = (negative ? "-" : "") + text.substring(start, pos);
        int val = Integer.parseInt(s);
        return (x, y, z) -> val;
    }

    private void skipWhitespace() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) {
            pos++;
        }
    }
}
