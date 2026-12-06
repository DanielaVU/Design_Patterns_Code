package observer;

import java.util.*;

public class Main {
    public static void main(String[] args) { new DuckSimulator().simulate(new CountingDuckFactory()); }
}
