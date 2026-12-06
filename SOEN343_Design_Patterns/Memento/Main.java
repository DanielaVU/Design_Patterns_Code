package memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor(); History history = new History(editor);
        history.edit("Hello"); history.edit("Hello world");
        System.out.println(editor.getText()); history.undo(); System.out.println(editor.getText());
        if (!editor.getText().equals("Hello")) { throw new AssertionError("Undo failed"); }
    }
}
