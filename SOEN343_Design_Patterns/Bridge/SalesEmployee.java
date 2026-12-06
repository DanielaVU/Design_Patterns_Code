package bridge;

public class SalesEmployee extends Employee {
    private final double commission;
    public SalesEmployee(Pay pay, double monthly, double hourly, int hours, double commission) {
        super(pay, monthly, hourly, hours); this.commission = commission;
    }
    public double getCommission() { return commission; }
    public double calcSalary() { return pay.paySalesEmp(this); }
}
