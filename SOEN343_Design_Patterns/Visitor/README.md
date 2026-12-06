# Visitor

**Lecture source:** After-midterm PDF p. 143 (recap only); pp. 130–137 (Composite example used as an illustrative domain)

Visitor over the lecture menu tree to separate price and vegetarian-menu operations from the elements.

## 1. What is it used for?

**Behavioral pattern.** Use it when you want to add new operations over a collection of different object types without putting every operation in the element classes.

**Exam clue:** Double dispatch: element type and visitor type together select the operation. Adding element types requires updating visitors.

## 2. General anatomy

![General Visitor class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Menu visitors

![Menu visitors class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Element | MenuComponent |
| Concrete elements | Menu and MenuItem |
| Visitor | MenuVisitor |
| Concrete visitors | PriceVisitor, VegetarianVisitor |
| Client | Main |

## 5. Who creates what, and who calls what?

Main calls diner.accept(priceVisitor). Menu.accept calls visitor.visit(this), selecting visit(Menu). The visitor traverses children, whose accept methods select the corresponding visit overload. PriceVisitor adds prices; VegetarianVisitor prints vegetarian items.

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
java -cp out visitor.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

IMPORTANT: Visitor is checked in the recap, but no dedicated implementation/example is available in the supplied PDFs. This is an illustrative extension of the menu example, not a claim that Visitor was taught using menus.
