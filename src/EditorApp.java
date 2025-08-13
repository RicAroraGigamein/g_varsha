class TextEditor {
    private StringBuilder document = new StringBuilder();

    public void type(String text) {
        document.append(text);
    }

    public String getContent() {
        return document.toString();
    }
}

public class EditorApp {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.type("Hello, ");
        editor.type("world!");
        System.out.println(editor.getContent());
    }
}
