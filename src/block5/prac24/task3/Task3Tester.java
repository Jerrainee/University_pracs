package block5.prac24.task3;

/**
 * Тестирование каркаса редактора документов.
 */
public class Task3Tester {
    public static void main(String[] args) {
        ICreateDocument factory = new CreateTextDocument();
        EditorFramework editor = new EditorFramework(factory);

        // Имитация команд меню File
        editor.fileNew();
        editor.fileSave();
        editor.fileOpen();
        editor.fileExit();
    }
}
