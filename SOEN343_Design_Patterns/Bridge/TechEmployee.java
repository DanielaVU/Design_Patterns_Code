package bridge;

public class TechEmployee extends Employee {
    public TechEmployee(Pay pay, double monthly, double hourly, int hours) { super(pay, monthly, hourly, hours); }
    public double calcSalary() { return pay.payTechEmp(this); }
}
