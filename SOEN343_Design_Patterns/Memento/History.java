package memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class History {
    private final TextEditor editor;
    private final Deque<TextEditor.Memento> snapshots = new ArrayDeque<>();
    public History(TextEditor editor) { this.editor = editor; }
    public void edit(String text) { snapshots.push(editor.save()); editor.setText(text); }
    public void undo() { if (!snapshots.isEmpty()) { editor.restore(snapshots.pop()); } }
}
