# Iterator

**Lecture source:** After-midterm PDF pp. 114–123

Pancake House (ArrayList) and Objectville Diner (fixed array) have a common traversal API. Includes the tree traversal example.

## Participants and reading order

Menu = collection interface; PancakeHouseMenu and DinerMenu = concrete collections; java.util.Iterator = iterator interface; DinerMenuIterator = custom iterator; Waitress = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out iterator.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The array uses a custom iterator; ArrayList already supplies one. The tree is a small labelled equivalent of the slide 120 diagram.
