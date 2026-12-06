package facade;

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade theater = new HomeTheaterFacade(new Amplifier(), new StreamingPlayer(),
                new Projector(), new Screen(), new TheaterLights(), new PopcornPopper());
        theater.watchMovie("A movie");
        theater.endMovie();
    }
}
