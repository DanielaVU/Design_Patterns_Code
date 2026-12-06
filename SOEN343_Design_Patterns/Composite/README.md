# Composite

**Lecture source:** After-midterm PDF pp. 125–138

Objectville menus now form a tree with a dessert submenu nested inside the diner menu.

## 1. What is it used for?

**Structural pattern.** Use it when objects form a tree and you want to treat a single object and a group of objects the same way.

**Exam clue:** A composite contains zero or more components; leaves have no children. A shared type allows recursive calls.

## 2. General anatomy

![General Composite class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Restaurant menu tree

![Restaurant menu tree class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Component | MenuComponent (abstract class) |
| Leaf | MenuItem |
| Composite | Menu |
| Client | Waitress (Main builds tree) |

The generic interface contains only the common operation; the code uses an abstract `MenuComponent` with default unsupported operations to make leaf and composite usage transparent.

## 5. Who creates what, and who calls what?

Main puts the dessert Menu inside the diner Menu, then gives allMenus to Waitress. Waitress calls allMenus.print(). Each Menu prints itself and calls print() on its children. A MenuItem prints its own data.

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
java -cp out composite.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Follows the transparent component API (unsupported operations throw). Menu data beyond the pasta shown on slide 132 is illustrative. This example assumes a tree, not cycles.
