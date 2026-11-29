package block5.prac23.task3;

/**
 * Базовый абстрактный класс для бинарных операций.
 */
public abstract class AbstractBinaryOperation implements Expression {

    protected final Expression left;
    protected final Expression right;

    public AbstractBinaryOperation(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate(int x) {
        return apply(left.evaluate(x), right.evaluate(x));
    }

    protected abstract int apply(int a, int b);
}
