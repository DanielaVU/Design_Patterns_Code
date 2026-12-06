package bridge;

public class PayPerMonth implements Pay {
    public double payTechEmp(TechEmployee employee) { return employee.monthlySalary; }
    public double paySalesEmp(SalesEmployee employee) { return employee.monthlySalary + employee.getCommission(); }
}
