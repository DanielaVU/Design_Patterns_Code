package facade;

public class Amplifier {
    public void on() { System.out.println("Amplifier on"); }
    public void setStreamingPlayer(StreamingPlayer player) { System.out.println("Amplifier input: streaming player"); }
    public void setSurroundSound() { System.out.println("Surround sound enabled"); }
    public void setVolume(int volume) { System.out.println("Volume: " + volume); }
    public void off() { System.out.println("Amplifier off"); }
}
