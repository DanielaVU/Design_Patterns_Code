# Builder

**Lecture source:** After-midterm PDF pp. 76–87 (vacation planner, house, car/manual)

Theme park vacation planning plus the car and manual example from the Director UML.

## 1. What is it used for?

**Creational pattern.** Use it to construct a complicated object step by step instead of using one giant constructor. The same sequence can also produce different representations.

**Exam clue:** Step-by-step construction; a director is optional, and product types need not share an interface.

## 2. General anatomy

![General Builder class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Director: car and manual

![Director: car and manual class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

### Fluent vacation planner

![Fluent vacation planner class diagram](diagrams/vacation.png)

[Open scalable SVG](diagrams/vacation.svg) · [Editable Graphviz source](diagrams/vacation.dot)

### House builder

![House builder class diagram](diagrams/house.png)

[Open scalable SVG](diagrams/house.svg) · [Editable Graphviz source](diagrams/house.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Director | Director |
| Builder interface | Builder |
| Concrete builders | CarBuilder, CarManualBuilder |
| Products | Car, Manual |
| Client | Main. Simpler variants: VacationPlan.Builder creates VacationPlan |
| Note | HouseBuilder creates House. |

`VacationPlan.Builder` is a nested static class, not the separate `Builder` interface. The HouseBuilder and VacationPlan.Builder examples do not implement that interface.

## 5. Who creates what, and who calls what?

Main passes CarBuilder to Director.makeSportsCar(). Director calls reset(), setSeats(), setEngine(), setTripComputer(), setGPS(). Main calls getResult(). Reusing the sequence with CarManualBuilder produces a manual. The vacation and house examples do not require a director.

## 6. UML legend

- Solid line with hollow triangle: inheritance (`extends`). Dashed line with hollow triangle: interface realization (`implements`). The triangle points to the parent/interface.
- Solid arrow: navigable association (a class stores a reference to another); hollow diamond: shared aggregation, with the diamond on the whole/wrapper side. `0..*` indicates a collection of references.
- Dashed open arrow: dependency, e.g. calls, creates or accepts as a parameter. Not every incidental Java dependency is shown.
- `+` public, `-` private, `#` protected, `~` package-private. Underlined members are static; italic members are abstract. Braces denote selected Java modifiers or UML notes. Blue headings = interfaces, violet = abstract classes, green = concrete classes, gray = Java library roles.
- Implementation diagrams list explicit declared fields and methods (including constructors); inherited methods and compiler-generated constructors are not repeated. The diagrams are class-level, not object/sequence diagrams; the earlier trace explains runtime calls.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out builder.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Vacation options, car features and manual text are illustrative completions. The car and manual example demonstrates the same sequence producing different representations.
