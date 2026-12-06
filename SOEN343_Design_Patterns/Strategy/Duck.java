package strategy;

public abstract class Duck {
    protected FlyBehavior flyBehavior;
    protected QuackBehavior quackBehavior;

    public void performFly() { flyBehavior.fly(); }
    public void performQuack() { quackBehavior.quack(); }
    public void setFlyBehavior(FlyBehavior behavior) { flyBehavior = behavior; }
    public void setQuackBehavior(QuackBehavior behavior) { quackBehavior = behavior; }
    public abstract void display();
}
