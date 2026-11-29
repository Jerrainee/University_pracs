package block5.prac24.task3;

/**
 * Фабричный интерфейс для создания документов.
 */
public interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen();
}
