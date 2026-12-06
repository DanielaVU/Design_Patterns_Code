# FactoryMethod

**Lecture source:** After-midterm PDF pp. 141 and 163–165 (factory diagram and duck example)

Single factory-method variant of the duck factory example: creator subclasses choose the quackable product.

## 1. What is it used for?

**Creational pattern.** Use it when a superclass has a workflow that needs a product, but subclasses should decide which concrete product is created.

**Exam clue:** Subclass overrides a creation method; unlike Abstract Factory, this example has one factory method and a shared workflow.

## 2. General anatomy

![General FactoryMethod class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Duck creators and products

![Duck creators and products class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Creator | DuckCreator |
| Factory method | createDuck() |
| Concrete creators | MallardDuckCreator, CountingDuckCreator |
| Product | Quackable |
| Concrete returned products | MallardDuck, QuackCounter |
| Client | Main |

RedheadDuck, RubberDuck and DuckCall are available product implementations in this folder but are not returned by the two supplied creator subclasses.

## 5. Who creates what, and who calls what?

Main selects a creator and calls simulate(). DuckCreator.simulate() calls createDuck(); the override creates either a MallardDuck or a QuackCounter wrapping a MallardDuck. The shared workflow then calls quack().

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
java -cp out factorymethod.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Reconstruction, not a separately supplied lecture listing: slide 165 shows the general Factory Method UML beside the Abstract Factory example. The single createDuck() version isolates Factory Method while keeping the same duck scenario.
