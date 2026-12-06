package facade;

public class StreamingPlayer {
    public void on() { System.out.println("Player on"); }
    public void play(String movie) { System.out.println("Playing " + movie); }
    public void stop() { System.out.println("Movie stopped"); }
    public void off() { System.out.println("Player off"); }
}
