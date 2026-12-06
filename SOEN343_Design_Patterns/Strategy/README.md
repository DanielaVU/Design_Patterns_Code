# Strategy

**Lecture source:** Midterm PDF pp. 113–118 (iDuck)

Duck simulator with independently interchangeable flying and quacking behaviors.

## 1. What is it used for?

**Behavioral pattern.** Use it when an object can do the same kind of job in several different ways and you want to switch between them without rewriting the object. Put each algorithm in a separate class.

**Exam clue:** Interchangeable algorithms at runtime; not a state machine. Duck has two independent strategies.

## 2. General anatomy

![General Strategy class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### iDuck: flying and quacking

![iDuck: flying and quacking class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Context | Duck |
| Strategy | FlyBehavior and QuackBehavior |
| Concrete strategies | FlyWithWings, FlyNoWay, FlyWithPlane, Quack, Squeak, Speak |
| Client | Main |

The general Context has one strategy field; `Duck` has two. The constructors of concrete ducks choose initial behaviors, while `Main` can replace them.

| Duck | Initial fly strategy | Initial quack strategy |
|---|---|---|
| MallardDuck | FlyWithWings | Quack |
| MuscovyDuck | FlyWithWings | Quack |
| RubberDuck | FlyNoWay | Squeak |
| DonaldDuck | FlyWithPlane | Speak |

## 5. Who creates what, and who calls what?

Main creates a MallardDuck; its constructor selects FlyWithWings and Quack. Duck.performFly() calls flyBehavior.fly(). Main later calls setFlyBehavior(new FlyNoWay()), so the same duck now cannot fly.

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
java -cp out strategy.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The lecture uses both FlyPiloting and FlyWithPlane as names for the same idea; this version follows the DonaldDuck constructor on p. 117 (FlyWithPlane).
