package iterator;

import java.util.*;

public interface Menu extends Iterable<MenuItem> {
    Iterator<MenuItem> createIterator();
    default Iterator<MenuItem> iterator() { return createIterator(); }
}
