package block5.prac23.task3;

public class Multiply extends AbstractBinaryOperation {
    public Multiply(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        return a * b;
    }
}
