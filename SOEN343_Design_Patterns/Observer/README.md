# Observer

**Lecture source:** After-midterm PDF pp. 148–179, especially 172–178

Quackologist observes ducks; includes the combined Duck Reunion simulator with adapter, decorator, abstract factory, composite and iterator.

## 1. What is it used for?

**Behavioral pattern.** Use it when many objects need to react automatically to something happening in another object without the publisher knowing their concrete types.

**Exam clue:** One-to-many notification. This implementation uses a helper object, not an observer list directly in every duck; there is no unsubscribe method in the supplied code.

## 2. General anatomy

![General Observer class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Notification mechanism: MallardDuck and Quackologist

![Notification mechanism: MallardDuck and Quackologist class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

### Combined duck simulator: creation and flock

![Combined duck simulator: creation and flock class diagram](diagrams/duck-reunion.png)

[Open scalable SVG](diagrams/duck-reunion.svg) · [Editable Graphviz source](diagrams/duck-reunion.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Publisher interface | QuackObservable |
| subscription helper | Observable |
| Concrete publishers | MallardDuck, RedheadDuck, RubberDuck, DuckCall and GooseAdapter |
| Subscriber | Observer |
| Concrete subscriber | Quackologist |
| Client | DuckSimulator / Main |

The supplementary Duck Reunion diagram emphasizes factory creation, wrappers and flock containment. Use the main Observer diagram for subscription/notification details. Both show the same code from different viewpoints. MallardDuck is the representative publisher in the main diagram; RedheadDuck, RubberDuck, DuckCall and GooseAdapter also delegate to their own Observable helper. The combined diagram includes those concrete classes.

## 5. Who creates what, and who calls what?

DuckSimulator registers a Quackologist with the Flock. Registrations reach the individual ducks through Flock and QuackCounter. When a duck quacks, it delegates notifyObservers() to Observable, which calls observer.update(duck) for each registered observer.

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
java -cp out observer.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Start with Observer, Observable, MallardDuck and Quackologist, then read the combined simulator. Flock and QuackCounter forward registrations to their children/wrapped subjects (the question posed on slide 177). Geese are observed but not counted as quacks.
