package factorymethod;

public abstract class DuckCreator {
    public abstract Quackable createDuck();
    public void simulate() {
        Quackable duck = createDuck();
        duck.quack();
    }
}
