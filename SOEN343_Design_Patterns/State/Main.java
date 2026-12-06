package state;

public class Main {
    public static void main(String[] args) {
        GumballMachine machine = new GumballMachine(2);
        machine.turnCrank();
        machine.insertQuarter(); machine.insertQuarter(); machine.ejectQuarter();
        machine.insertQuarter(); machine.turnCrank();
        machine.insertQuarter(); machine.turnCrank();
        machine.insertQuarter(); machine.turnCrank();
        if (machine.getCount() != 0) { throw new AssertionError("Expected sold out"); }
    }
}
