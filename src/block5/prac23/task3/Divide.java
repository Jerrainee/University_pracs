package block5.prac23.task3;

public class Divide extends AbstractBinaryOperation {
    public Divide(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("деление на ноль");
        }
        return a / b;
    }
}
