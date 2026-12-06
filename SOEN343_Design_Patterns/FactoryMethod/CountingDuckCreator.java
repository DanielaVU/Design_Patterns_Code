package factorymethod;

public class CountingDuckCreator extends DuckCreator {
    public Quackable createDuck() { return new QuackCounter(new MallardDuck()); }
}
