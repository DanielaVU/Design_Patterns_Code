package factorymethod;

public class Main {
    public static void main(String[] args) {
        DuckCreator plain = new MallardDuckCreator();
        DuckCreator counting = new CountingDuckCreator();
        plain.simulate(); counting.simulate();
        if (QuackCounter.getQuacks() != 1) { throw new AssertionError("Wrong count"); }
        System.out.println("Counted quacks: " + QuackCounter.getQuacks());
    }
}
