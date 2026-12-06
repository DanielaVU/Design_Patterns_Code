# Facade

**Lecture source:** After-midterm PDF pp. 53–59

Home theater: one watchMovie() call coordinates the popcorn popper, lights, screen, projector, amplifier and streaming player.

## 1. What is it used for?

**Structural pattern.** Use it when a subsystem is complicated and the client should be able to request a common task using a simple interface.

**Exam clue:** One convenient entry point for multiple classes. Subsystem classes remain independently usable.

## 2. General anatomy

![General Facade class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Home theater

![Home theater class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Facade | HomeTheaterFacade |
| Subsystems | Amplifier, StreamingPlayer, Projector, Screen, TheaterLights, PopcornPopper |
| Client | Main |

## 5. Who creates what, and who calls what?

Main creates the devices and the facade. watchMovie(movie) turns on the popper, dims lights, lowers the screen and configures projector, amplifier and player; endMovie() reverses the setup.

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
java -cp out facade.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Device classes simulate their actions through console output; there is no real hardware dependency.
