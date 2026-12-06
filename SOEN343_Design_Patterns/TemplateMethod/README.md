# TemplateMethod

**Lecture source:** After-midterm PDF pp. 63–73

Starbuzz coffee and tea recipes share a fixed sequence while subclasses implement the varying steps.

## 1. What is it used for?

**Behavioral pattern.** Use it when several algorithms share the same overall sequence of steps but some individual steps differ. Put the sequence in a superclass and let subclasses fill in the varying steps.

**Exam clue:** Fixed algorithm skeleton, subclass overrides steps. Unlike Strategy, this uses inheritance for the variation.

## 2. General anatomy

![General TemplateMethod class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Starbuzz coffee and tea

![Starbuzz coffee and tea class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| AbstractClass | CaffeineBeverage |
| ConcreteClassA/B | Coffee and Tea |
| templateMethod | prepareRecipe() |
| varying steps | brew(), addCondiments() |
| Client | Main |

The template is final in the Java implementation. The shared `boilWater` and `pourInCup` methods are private; the variable `brew` and `addCondiments` methods are protected abstract.

## 5. Who creates what, and who calls what?

Main calls coffee.prepareRecipe(). The final superclass method calls boilWater(), brew(), pourInCup(), addCondiments() in that order. Coffee and Tea implement brew and addCondiments differently.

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
java -cp out templatemethod.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The lecture also motivates Template Method with DOC/CSV/PDF data mining. The Starbuzz example is the primary implementation here.
