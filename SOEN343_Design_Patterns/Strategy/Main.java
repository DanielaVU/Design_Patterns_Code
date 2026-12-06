package strategy;

public class Main {
    public static void main(String[] args) {
        Duck[] ducks = {new MallardDuck(), new MuscovyDuck(), new RubberDuck(), new DonaldDuck()};
        for (Duck duck : ducks) {
            duck.display();
            duck.performQuack();
            duck.performFly();
        }
        // Change the strategy without changing the Duck class.
        ducks[0].setFlyBehavior(new FlyNoWay());
        ducks[0].performFly();
    }
}
