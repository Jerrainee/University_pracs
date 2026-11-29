package block5.prac24.task3;

public class Task3Tester {
    public static void main(String[] args) {
        ICreateDocument factory = new CreateTextDocument();
        EditorFramework editor = new EditorFramework(factory);

        editor.fileNew();
        editor.fileSave();
        editor.fileOpen();
        editor.fileExit();
    }
}
