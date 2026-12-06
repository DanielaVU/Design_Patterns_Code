package strategy;

public class DonaldDuck extends Duck {
    public DonaldDuck() { flyBehavior = new FlyWithPlane(); quackBehavior = new Speak(); }
    public void display() { System.out.println("Donald Duck"); }
}
