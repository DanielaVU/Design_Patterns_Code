# Observer

**Lecture source:** After-midterm PDF pp. 148–179, especially 172–178

Quackologist observes ducks; includes the combined Duck Reunion simulator with adapter, decorator, abstract factory, composite and iterator.

## Participants and reading order

QuackObservable = subject interface; Observable = subscription helper; ducks = concrete subjects; Observer = listener; Quackologist = concrete observer.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out observer.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Start with Observer, Observable, MallardDuck and Quackologist, then read the combined simulator. Flock and QuackCounter forward registrations to their children/wrapped subjects (the question posed on slide 177). Geese are observed but not counted as quacks.
