# Command

**Lecture source:** After-midterm PDF pp. 94–110

Remote control with interchangeable light and garage door commands, undo and history.

## Participants and reading order

Command = interface; LightOnCommand and GarageDoorOpenCommand = commands; Light/GarageDoor = receivers; SimpleRemoteControl = invoker; Main = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out command.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Slide 106 shows undo simply calling light.off(). Here each command saves previous state so repeated button presses undo correctly as well, using the history idea from slide 107.
