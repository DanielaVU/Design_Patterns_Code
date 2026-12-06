package memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    private String text = "";
    public void setText(String text) { this.text = text; }
    public String getText() { return text; }
    public Memento save() { return new Memento(text); }
    public void restore(Memento memento) { text = memento.text; }
    public static final class Memento {
        private final String text;
        private Memento(String text) { this.text = text; }
    }
}
