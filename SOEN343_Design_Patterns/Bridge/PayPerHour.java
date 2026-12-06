package bridge;

public class PayPerHour implements Pay {
    public double payTechEmp(TechEmployee employee) { return employee.hourlyRate * employee.hours; }
    public double paySalesEmp(SalesEmployee employee) { return employee.hourlyRate * employee.hours + employee.getCommission(); }
}
