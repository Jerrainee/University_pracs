package block5.prac24.task3;

/**
 * Каркас приложения редактора (не привязан к конкретному типу документа).
 */
public class EditorFramework {

    private final ICreateDocument documentFactory;
    private IDocument currentDocument;

    public EditorFramework(ICreateDocument documentFactory) {
        this.documentFactory = documentFactory;
    }

    public void fileNew() {
        if (currentDocument != null) {
            currentDocument.close();
        }
        currentDocument = documentFactory.createNew();
        currentDocument.open();
    }

    public void fileOpen() {
        if (currentDocument != null) {
            currentDocument.close();
        }
        currentDocument = documentFactory.createOpen();
        currentDocument.open();
    }

    public void fileSave() {
        if (currentDocument != null) {
            currentDocument.save();
        } else {
            System.out.println("нет файла");
        }
    }

    public void fileExit() {
        if (currentDocument != null) {
            currentDocument.close();
            currentDocument = null;
        }
        System.out.println("выход");
    }
}
