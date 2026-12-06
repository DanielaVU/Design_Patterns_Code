package abstractfactory;

public class Main {
    public static void main(String[] args) {
        DuckSimulator simulator = new DuckSimulator();
        simulator.simulate(new DuckFactory());
        simulator.simulate(new CountingDuckFactory());
        System.out.println("The ducks quacked " + QuackCounter.getQuacks() + " times");
        if (QuackCounter.getQuacks() != 4) { throw new AssertionError("Wrong quack count"); }
    }
}
