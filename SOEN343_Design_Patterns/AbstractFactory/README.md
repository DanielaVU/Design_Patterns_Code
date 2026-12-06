# AbstractFactory

**Lecture source:** After-midterm PDF pp. 148–166 (Duck Reunion)

DuckFactory and CountingDuckFactory create related families of plain or decorated quackables.

## Participants and reading order

AbstractDuckFactory = abstract factory; DuckFactory and CountingDuckFactory = concrete factories; Quackable = product interface; DuckSimulator = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out abstractfactory.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The slides explicitly call the duck factory an abstract factory. This implementation follows the four creation methods shown on pp. 163–165.
