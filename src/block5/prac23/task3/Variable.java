package block5.prac23.task3;

/**
 * Переменная (например, "x").
 */
public class Variable implements Expression {
    private final String name;

    public Variable(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int evaluate(int x) {
        return x;
    }
}
