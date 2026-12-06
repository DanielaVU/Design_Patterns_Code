# Command

**Lecture source:** After-midterm PDF pp. 94–110

Remote control with interchangeable light and garage door commands, undo and history.

## 1. What is it used for?

**Behavioral pattern.** Use it to turn a request into an object. The sender can trigger, store or undo requests without knowing how the receiver performs them.

**Exam clue:** Invoker triggers a command; command knows its receiver. The implementation stores prior state for reliable undo.

## 2. General anatomy

![General Command class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Remote control and undo

![Remote control and undo class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Invoker | SimpleRemoteControl |
| Command | Command |
| Concrete commands | LightOnCommand, LightOffCommand, GarageDoorOpenCommand |
| Receivers | Light, GarageDoor |
| Client | Main |

## 5. Who creates what, and who calls what?

Main constructs Light and LightOnCommand(light), then sets the remote slot. buttonWasPressed() invokes execute(), which calls light.on(). The remote saves the command in history; undoButtonWasPressed() calls undo() on the last command.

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
java -cp out command.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Slide 106 shows undo simply calling light.off(). Here each command saves previous state so repeated button presses undo correctly as well, using the history idea from slide 107.
