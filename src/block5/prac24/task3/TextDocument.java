package block5.prac24.task3;

/**
 * Текстовый документ.
 */
public class TextDocument implements IDocument {
    private final String title;
    private boolean isOpen;

    public TextDocument(String title) {
        this.title = title;
        this.isOpen = false;
    }

    @Override
    public void open() {
        isOpen = true;
        System.out.println("открыт");
    }

    @Override
    public void save() {
        System.out.println("сохранен");
    }

    @Override
    public void close() {
        isOpen = false;
        System.out.println("закрыт");
    }

    @Override
    public String getTitle() {
        return title;
    }
}
