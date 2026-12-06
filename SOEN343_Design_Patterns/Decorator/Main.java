package decorator;

public class Main {
    public static void main(String[] args) {
        Beverage order = new DarkRoast();
        order = new Mocha(order);
        order = new Whip(order);
        System.out.printf("%s: $%.2f%n", order.getDescription(), order.cost());
        if (Math.abs(order.cost() - 1.29) > 0.001) { throw new AssertionError("Wrong cost"); }
        Beverage second = new Whip(new Mocha(new Mocha(new Espresso())));
        System.out.printf("%s: $%.2f%n", second.getDescription(), second.cost());
        Beverage third = new Milk(new Soy(new HouseBlend()));
        System.out.printf("%s: $%.2f%n", third.getDescription(), third.cost());
    }
}
