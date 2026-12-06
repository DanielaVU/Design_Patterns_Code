# State

**Lecture source:** After-midterm PDF pp. 29–39

Mighty Gumball machine, including all four states and state transitions.

## Participants and reading order

GumballMachine = context; State = interface; NoQuarterState, HasQuarterState, SoldState, SoldOutState = concrete states.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out state.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.


