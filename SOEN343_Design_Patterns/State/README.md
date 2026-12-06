# State

**Lecture source:** After-midterm PDF pp. 29–39

Mighty Gumball machine, including all four states and state transitions.

## 1. What is it used for?

**Behavioral pattern.** Use it when an object behaves differently depending on its current state and the same actions would otherwise require large conditional statements.

**Exam clue:** Behavior follows internal state and transitions; Strategy usually represents a chosen algorithm.

## 2. General anatomy

![General State class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Mighty Gumball machine

![Mighty Gumball machine class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Context | GumballMachine |
| State | State |
| Concrete states | NoQuarterState, HasQuarterState, SoldState, SoldOutState |
| Client | Main |

`GumballMachine` holds four reusable state instances plus its current `state` reference; the four state classes each hold a reference back to the machine.

## 5. Who creates what, and who calls what?

Main creates GumballMachine. insertQuarter() delegates to NoQuarterState, which changes the machine to HasQuarterState. turnCrank() changes to SoldState; dispense() releases a ball and moves to NoQuarterState or SoldOutState.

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
java -cp out state.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.


