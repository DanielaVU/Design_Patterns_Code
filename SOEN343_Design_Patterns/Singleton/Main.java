package singleton;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Eager: " + (EagerSingleton.getInstance() == EagerSingleton.getInstance()));
        System.out.println("Static block: " + (StaticBlockSingleton.getInstance() == StaticBlockSingleton.getInstance()));
        System.out.println("Lazy: " + (LazySingleton.getInstance() == LazySingleton.getInstance()));
        System.out.println("Synchronized: " + (ThreadSafeSingleton.getInstance() == ThreadSafeSingleton.getInstance()));
        Singleton[] results = new Singleton[2];
        Thread first = new Thread(() -> results[0] = Singleton.getInstance());
        Thread second = new Thread(() -> results[1] = Singleton.getInstance());
        first.start(); second.start(); first.join(); second.join();
        if (results[0] != results[1]) { throw new AssertionError("Different instances"); }
        System.out.println("Double-checked locking: " + (results[0] == results[1]));
    }
}
