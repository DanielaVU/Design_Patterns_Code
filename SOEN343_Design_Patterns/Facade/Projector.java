package facade;

public class Projector {
    public void on() { System.out.println("Projector on"); }
    public void setInput(StreamingPlayer player) { System.out.println("Projector input: streaming player"); }
    public void wideScreenMode() { System.out.println("Widescreen mode"); }
    public void off() { System.out.println("Projector off"); }
}
