# Memento

**Lecture source:** Midterm PDF p. 111, slide 4 (editing Undo example)

Text editor undo through snapshots of editor state.

## 1. What is it used for?

**Behavioral pattern.** Use it to save and restore an earlier state of an object without exposing the details of that state to the rest of the application.

**Exam clue:** Snapshot of state, not an executable action. The editor alone reads the private snapshot contents.

## 2. General anatomy

![General Memento class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### Text editor snapshots

![Text editor snapshots class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Originator | TextEditor |
| Memento | TextEditor.Memento (nested immutable snapshot) |
| Caretaker | History |
| Client | Main |

## 5. Who creates what, and who calls what?

Main calls history.edit("Hello"). History saves editor.save() before setting text. A second edit saves the previous text. undo() pops a snapshot and hands it back to editor.restore().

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
java -cp out memento.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Only the undo scenario is provided on the slide; the editor, snapshot and history classes are a teaching reconstruction, not slide code.
