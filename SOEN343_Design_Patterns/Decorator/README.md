# Decorator

**Lecture source:** After-midterm PDF pp. 3–25

Starbuzz Coffee: drinks decorated with milk, mocha, soy and whip.

## 1. What is it used for?

**Structural pattern.** Use it to add responsibilities to one object dynamically by wrapping it in another object of the same common type. Multiple wrappers can be stacked.

**Exam clue:** Same common type; each wrapper holds another component. Unlike Adapter, it does not change the interface.

## 2. General anatomy

![General Decorator class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Starbuzz Coffee

![Starbuzz Coffee class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Component | Beverage (abstract class) |
| Concrete components | DarkRoast, Decaf, Espresso, HouseBlend |
| Base decorator | CondimentDecorator |
| Concrete decorators | Milk, Mocha, Soy, Whip |
| Client | Main |

## 5. Who creates what, and who calls what?

Main creates DarkRoast, wraps it in Mocha, then wraps that in Whip. Whip.cost() calls Mocha.cost(), which calls DarkRoast.cost(). The costs return outward: 0.99 + 0.20 + 0.10 = 1.29.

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
java -cp out decorator.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The first order reproduces the slide 15 cost chain. Other prices not displayed explicitly are illustrative.
