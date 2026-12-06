# Builder

**Lecture source:** After-midterm PDF pp. 76–87 (vacation planner, house, car/manual)

Theme park vacation planning plus the car and manual example from the Director UML.

## Participants and reading order

VacationPlan.Builder = fluent builder; Builder = car construction interface; CarBuilder and CarManualBuilder = concrete builders; Director = fixed construction sequence.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out builder.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Vacation options, car features and manual text are illustrative completions. The car and manual example demonstrates the same sequence producing different representations.
