# Composite

**Lecture source:** After-midterm PDF pp. 125–138

Objectville menus now form a tree with a dessert submenu nested inside the diner menu.

## Participants and reading order

MenuComponent = common component; Menu = composite; MenuItem = leaf; Waitress = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out composite.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

Follows the transparent component API (unsupported operations throw). Menu data beyond the pasta shown on slide 132 is illustrative. This example assumes a tree, not cycles.
