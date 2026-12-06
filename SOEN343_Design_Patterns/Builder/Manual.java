package builder;

import java.util.ArrayList;
import java.util.List;

public class Manual {
    final List<String> instructions = new ArrayList<>();
    public String toString() { return "Manual: " + String.join("; ", instructions); }
}
