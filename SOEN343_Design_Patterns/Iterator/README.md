# Iterator

**Lecture source:** After-midterm PDF pp. 114–123

Pancake House (ArrayList) and Objectville Diner (fixed array) have a common traversal API. Includes the tree traversal example.

## 1. What is it used for?

**Behavioral pattern.** Use it to traverse a collection without exposing how it stores its data. Different collections and traversal algorithms can share the same traversal interface.

**Exam clue:** Collection creates/provides the iterator; client calls traversal methods. Iterator state is independent; Java ArrayList already supplies one.

## 2. General anatomy

![General Iterator class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Restaurant menus

![Restaurant menus class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

### Tree: breadth-first and depth-first

![Tree: breadth-first and depth-first class diagram](diagrams/tree.png)

[Open scalable SVG](diagrams/tree.svg) · [Editable Graphviz source](diagrams/tree.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Client | Waitress (Main assembles menus) |
| IterableCollection | Menu (extends Iterable<MenuItem>) |
| ConcreteCollections | PancakeHouseMenu, DinerMenu |
| Iterator | java.util.Iterator<MenuItem> |
| ConcreteIterator | DinerMenuIterator or the built-in ArrayList iterator. Tree variant: TreeCollection, DepthFirstIterator, BreadthFirstIterator. |

`ArrayList iterator` is a conceptual label for a JDK-supplied iterator, not an additional Java file. The array iterator in the code holds `items`, `size`, and `position`, rather than a reference to the `DinerMenu` object. `Menu.iterator()` delegates to `createIterator()`.

## 5. Who creates what, and who calls what?

Main constructs both menus and Waitress. Waitress calls createIterator() on each Menu. PancakeHouseMenu returns menuItems.iterator(); DinerMenu creates DinerMenuIterator(menuItems, numberOfItems). Waitress loops using hasNext() and next(). Each new iterator has its own position.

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
java -cp out iterator.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The array uses a custom iterator; ArrayList already supplies one. The tree is a small labelled equivalent of the slide 120 diagram.
