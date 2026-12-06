package state;

public class SoldState implements State {
    private final GumballMachine machine;
    public SoldState(GumballMachine machine) { this.machine = machine; }
    public void insertQuarter() { System.out.println("Please wait"); }
    public void ejectQuarter() { System.out.println("You already turned the crank"); }
    public void turnCrank() { System.out.println("Turning twice does not get another gumball"); }
    public void dispense() {
        machine.releaseBall();
        if (machine.getCount() > 0) { machine.setState(machine.getNoQuarterState()); }
        else { System.out.println("Out of gumballs!"); machine.setState(machine.getSoldOutState()); }
    }
}
