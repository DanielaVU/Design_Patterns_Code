# Bridge

**Lecture source:** Midterm PDF pp. 142–145

Employee type and payment type are independent hierarchies; the shape/color example is also included.

## 1. What is it used for?

**Structural pattern.** Use it when two dimensions of a design need to vary independently. Instead of creating a subclass for every combination, connect the two hierarchies using an object reference.

**Exam clue:** Two independent dimensions; avoid a class for each combination (e.g. hourly tech, monthly tech, hourly sales...).

## 2. General anatomy

![General Bridge class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Employee type and payment type

![Employee type and payment type class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

### Shape and color

![Shape and color class diagram](diagrams/shapes.png)

[Open scalable SVG](diagrams/shapes.svg) · [Editable Graphviz source](diagrams/shapes.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Abstraction | Employee / Shape |
| Refined abstraction | TechEmployee, SalesEmployee / Circle, Square |
| Implementation | Pay / Color |
| Concrete implementations | PayPerHour, PayPerMonth / Red, Blue |
| Client | Main |

## 5. Who creates what, and who calls what?

Main creates a TechEmployee with PayPerMonth. calcSalary() delegates to pay.payTechEmp(this). Main swaps the Pay object to PayPerHour without changing the employee type. Similarly a Circle delegates to its Color.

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
java -cp out bridge.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Salary formulas and figures are illustrative completions, not values specified on the slides.
