package iterator;

import java.util.*;

public class DinerMenuIterator implements Iterator<MenuItem> {
    private final MenuItem[] items;
    private final int size;
    private int position;
    public DinerMenuIterator(MenuItem[] items, int size) { this.items = items; this.size = size; }
    public boolean hasNext() { return position < size; }
    public MenuItem next() {
        if (!hasNext()) { throw new NoSuchElementException(); }
        return items[position++];
    }
}
