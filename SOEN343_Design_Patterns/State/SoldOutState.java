package state;

public class SoldOutState implements State {
    private final GumballMachine machine;
    public SoldOutState(GumballMachine machine) { this.machine = machine; }
    public void insertQuarter() { System.out.println("Sold out; no quarter accepted"); }
    public void ejectQuarter() { System.out.println("No quarter to return"); }
    public void turnCrank() { System.out.println("Sold out"); }
    public void dispense() { System.out.println("No gumball dispensed"); }
}
