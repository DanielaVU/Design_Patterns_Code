# Singleton

**Lecture source:** Midterm PDF pp. 139–141

All five initialization variants from the slides.

## 1. What is it used for?

**Creational pattern.** Use it when exactly one instance of a class should be shared and callers need a common way of accessing it.

**Exam clue:** One instance per class/classloader; unsynchronized lazy initialization is not thread-safe. Static fields/methods are underlined.

## 2. General anatomy

![General Singleton class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Five alternative Singleton classes

![Five alternative Singleton classes class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Singleton | each of Singleton, EagerSingleton, StaticBlockSingleton, LazySingleton, ThreadSafeSingleton (alternative implementations) |
| Client | Main |

The five classes are independent variants, not subclasses or cooperating objects: eager initialization, static block initialization, lazy initialization, synchronized getter, and double-checked locking with volatile.

## 5. Who creates what, and who calls what?

Main calls getInstance(). The class returns its own static instance; the private constructor prevents ordinary callers from creating another. The lazy versions create it only when first requested.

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
java -cp out singleton.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The unsynchronized lazy variant is deliberately not thread-safe (as in the lecture). The five classes are alternative implementations, not five objects of one class.
