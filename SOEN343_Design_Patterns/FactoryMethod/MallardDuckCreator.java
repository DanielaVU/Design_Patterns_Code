package factorymethod;

public class MallardDuckCreator extends DuckCreator {
    public Quackable createDuck() { return new MallardDuck(); }
}
