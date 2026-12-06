package facade;

public class HomeTheaterFacade {
    private final Amplifier amp;
    private final StreamingPlayer player;
    private final Projector projector;
    private final Screen screen;
    private final TheaterLights lights;
    private final PopcornPopper popper;
    public HomeTheaterFacade(Amplifier amp, StreamingPlayer player, Projector projector,
                             Screen screen, TheaterLights lights, PopcornPopper popper) {
        this.amp = amp; this.player = player; this.projector = projector;
        this.screen = screen; this.lights = lights; this.popper = popper;
    }
    public void watchMovie(String movie) {
        popper.on();
        popper.pop();
        lights.dim(10);
        screen.down();
        projector.on();
        projector.setInput(player);
        projector.wideScreenMode();
        amp.on();
        amp.setStreamingPlayer(player);
        amp.setSurroundSound();
        amp.setVolume(5);
        player.on();
        player.play(movie);
    }
    public void endMovie() {
        popper.off(); lights.on(); screen.up(); projector.off(); amp.off(); player.stop(); player.off();
    }
}
