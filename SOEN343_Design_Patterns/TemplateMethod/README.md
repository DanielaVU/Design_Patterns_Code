# TemplateMethod

**Lecture source:** After-midterm PDF pp. 63–73

Starbuzz coffee and tea recipes share a fixed sequence while subclasses implement the varying steps.

## Participants and reading order

CaffeineBeverage = abstract class; prepareRecipe() = template method; Coffee and Tea = concrete classes.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out templatemethod.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The lecture also motivates Template Method with DOC/CSV/PDF data mining. The Starbuzz example is the primary implementation here.
