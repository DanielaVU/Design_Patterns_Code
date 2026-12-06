package state;

public class NoQuarterState implements State {
    private final GumballMachine machine;
    public NoQuarterState(GumballMachine machine) { this.machine = machine; }
    public void insertQuarter() { System.out.println("You inserted a quarter"); machine.setState(machine.getHasQuarterState()); }
    public void ejectQuarter() { System.out.println("You have not inserted a quarter"); }
    public void turnCrank() { System.out.println("You turned, but there is no quarter"); }
    public void dispense() { System.out.println("You need to pay first"); }
}
