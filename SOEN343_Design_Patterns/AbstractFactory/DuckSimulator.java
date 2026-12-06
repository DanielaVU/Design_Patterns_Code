package abstractfactory;

public class DuckSimulator {
    public void simulate(AbstractDuckFactory factory) {
        Quackable mallard = factory.createMallardDuck();
        Quackable redhead = factory.createRedheadDuck();
        Quackable duckCall = factory.createDuckCall();
        Quackable rubber = factory.createRubberDuck();
        simulate(mallard); simulate(redhead); simulate(duckCall); simulate(rubber);
    }
    private void simulate(Quackable duck) { duck.quack(); }
}
