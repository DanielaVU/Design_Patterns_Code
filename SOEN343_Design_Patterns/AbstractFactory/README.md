# AbstractFactory

**Lecture source:** After-midterm PDF pp. 148–166 (Duck Reunion)

DuckFactory and CountingDuckFactory create related families of plain or decorated quackables.

## 1. What is it used for?

**Creational pattern.** Use it when you need a consistent set of related products without hard-coding the concrete classes into the client.

**Exam clue:** One factory object creates a family. Here all product roles share the Quackable interface, unlike the generic diagram with two product interfaces.

## 2. General anatomy

![General AbstractFactory class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Plain and counted duck families

![Plain and counted duck families class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| AbstractFactory | AbstractDuckFactory (abstract class) |
| Concrete factories | DuckFactory and CountingDuckFactory |
| Products | Quackable, with MallardDuck, RedheadDuck, DuckCall, RubberDuck and QuackCounter |
| Client | DuckSimulator (configured by Main) |

## 5. Who creates what, and who calls what?

Main passes DuckFactory or CountingDuckFactory to DuckSimulator. The simulator requests each duck through the abstract factory. The first returns plain ducks; the second returns ducks wrapped in QuackCounter. The simulator only calls quack() through Quackable.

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
java -cp out abstractfactory.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The slides explicitly call the duck factory an abstract factory. This implementation follows the four creation methods shown on pp. 163–165.
