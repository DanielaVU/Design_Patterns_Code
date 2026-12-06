package state;

public class GumballMachine {
    private final State soldOutState = new SoldOutState(this);
    private final State noQuarterState = new NoQuarterState(this);
    private final State hasQuarterState = new HasQuarterState(this);
    private final State soldState = new SoldState(this);
    private State state;
    private int count;
    public GumballMachine(int count) {
        if (count < 0) { throw new IllegalArgumentException("Negative stock"); }
        this.count = count;
        state = count > 0 ? noQuarterState : soldOutState;
    }
    public void insertQuarter() { state.insertQuarter(); }
    public void ejectQuarter() { state.ejectQuarter(); }
    public void turnCrank() { state.turnCrank(); state.dispense(); }
    public void setState(State state) { this.state = state; }
    public State getNoQuarterState() { return noQuarterState; }
    public State getHasQuarterState() { return hasQuarterState; }
    public State getSoldState() { return soldState; }
    public State getSoldOutState() { return soldOutState; }
    public int getCount() { return count; }
    public void releaseBall() {
        if (count > 0) { count--; System.out.println("A gumball comes rolling out"); }
    }
}
