package block5.prac24.task3;

/**
 * Конкретная фабрика текстовых документов.
 */
public class CreateTextDocument implements ICreateDocument {

    @Override
    public IDocument createNew() {
        return new TextDocument("новый документ");
    }

    @Override
    public IDocument createOpen() {
        return new TextDocument("открытый документ");
    }
}
