package bridge;

public abstract class Employee {
    protected Pay pay;
    protected double monthlySalary;
    protected double hourlyRate;
    protected int hours;
    public Employee(Pay pay, double monthlySalary, double hourlyRate, int hours) {
        this.pay = pay; this.monthlySalary = monthlySalary; this.hourlyRate = hourlyRate; this.hours = hours;
    }
    public void setPay(Pay pay) { this.pay = pay; }
    public abstract double calcSalary();
}
