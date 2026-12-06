# Memento

**Lecture source:** Midterm PDF p. 111, slide 4 (editing Undo example)

Text editor undo through snapshots of editor state.

## Participants and reading order

TextEditor = originator; Memento = immutable snapshot; History = caretaker.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out memento.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Only the undo scenario is provided on the slide; the editor, snapshot and history classes are a teaching reconstruction, not slide code.
