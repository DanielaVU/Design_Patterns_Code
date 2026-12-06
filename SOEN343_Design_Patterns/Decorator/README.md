# Decorator

**Lecture source:** After-midterm PDF pp. 3–25

Starbuzz Coffee: drinks decorated with milk, mocha, soy and whip.

## Participants and reading order

Beverage = component; coffees = concrete components; CondimentDecorator = base wrapper; condiments = concrete decorators.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out decorator.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The first order reproduces the slide 15 cost chain. Other prices not displayed explicitly are illustrative.
