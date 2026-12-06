# Strategy

**Lecture source:** Midterm PDF pp. 113–118 (iDuck)

Duck simulator with independently interchangeable flying and quacking behaviors.

## Participants and reading order

Duck = context; FlyBehavior and QuackBehavior = strategy interfaces; concrete behaviors implement each algorithm; Main chooses and swaps behavior.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out strategy.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The lecture uses both FlyPiloting and FlyWithPlane as names for the same idea; this version follows the DonaldDuck constructor on p. 117 (FlyWithPlane).
