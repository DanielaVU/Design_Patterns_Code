package strategy;

public class MuscovyDuck extends Duck {
    public MuscovyDuck() { flyBehavior = new FlyWithWings(); quackBehavior = new Quack(); }
    public void display() { System.out.println("Muscovy duck"); }
}
