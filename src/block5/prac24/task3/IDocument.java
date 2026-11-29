package block5.prac24.task3;

/**
 * Практическая работа № 24. Задание 3.
 * Базовый интерфейс документа.
 */
public interface IDocument {
    void open();
    void save();
    void close();
    String getTitle();
}
