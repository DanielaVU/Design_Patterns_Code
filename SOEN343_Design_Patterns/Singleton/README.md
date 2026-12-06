# Singleton

**Lecture source:** Midterm PDF pp. 139–141

All five initialization variants from the slides.

## Participants and reading order

Each Singleton class has a private constructor, a static instance and a static getInstance(). Main verifies identity.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out singleton.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The unsynchronized lazy variant is deliberately not thread-safe (as in the lecture). The five classes are alternative implementations, not five objects of one class.
