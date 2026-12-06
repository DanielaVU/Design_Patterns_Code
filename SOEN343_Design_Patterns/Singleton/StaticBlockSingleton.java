package singleton;

public final class StaticBlockSingleton {
    private static final StaticBlockSingleton instance;
    private StaticBlockSingleton() {}
    static { instance = new StaticBlockSingleton(); }
    public static StaticBlockSingleton getInstance() { return instance; }
}
