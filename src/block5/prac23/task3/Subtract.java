package block5.prac23.task3;

public class Subtract extends AbstractBinaryOperation {
    public Subtract(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        return a - b;
    }
}
