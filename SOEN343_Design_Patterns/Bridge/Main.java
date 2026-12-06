package bridge;

public class Main {
    public static void main(String[] args) {
        Employee tech = new TechEmployee(new PayPerMonth(), 5000, 35, 160);
        Employee sales = new SalesEmployee(new PayPerHour(), 4000, 25, 160, 500);
        System.out.println("Tech monthly: " + tech.calcSalary());
        System.out.println("Sales hourly: " + sales.calcSalary());
        tech.setPay(new PayPerHour());
        System.out.println("Same tech employee, hourly: " + tech.calcSalary());
        new Circle(new Red()).draw();
        new Square(new Blue()).draw();
    }
}
