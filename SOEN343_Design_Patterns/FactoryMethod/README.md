# FactoryMethod

**Lecture source:** After-midterm PDF pp. 141 and 163–165 (factory diagram and duck example)

Single factory-method variant of the duck factory example: creator subclasses choose the quackable product.

## Participants and reading order

DuckCreator = creator; createDuck() = factory method; MallardDuckCreator and CountingDuckCreator = concrete creators.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out factorymethod.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Reconstruction, not a separately supplied lecture listing: slide 165 shows the general Factory Method UML beside the Abstract Factory example. The single createDuck() version isolates Factory Method while keeping the same duck scenario.
