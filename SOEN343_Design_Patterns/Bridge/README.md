# Bridge

**Lecture source:** Midterm PDF pp. 142–145

Employee type and payment type are independent hierarchies; the shape/color example is also included.

## Participants and reading order

Employee and Shape = abstractions; TechEmployee/SalesEmployee and Circle/Square = refined abstractions; Pay and Color = implementation interfaces.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out bridge.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Salary formulas and figures are illustrative completions, not values specified on the slides.
