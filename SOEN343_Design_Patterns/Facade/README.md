# Facade

**Lecture source:** After-midterm PDF pp. 53–59

Home theater: one watchMovie() call coordinates the popcorn popper, lights, screen, projector, amplifier and streaming player.

## Participants and reading order

HomeTheaterFacade = facade; device classes = subsystem; Main = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out facade.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Device classes simulate their actions through console output; there is no real hardware dependency.
