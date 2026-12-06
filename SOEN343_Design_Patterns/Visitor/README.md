# Visitor

**Lecture source:** After-midterm PDF p. 143 (recap only); pp. 130–137 (Composite example used as an illustrative domain)

Visitor over the lecture menu tree to separate price and vegetarian-menu operations from the elements.

## Participants and reading order

MenuComponent = element interface; Menu/MenuItem = concrete elements; MenuVisitor = visitor interface; PriceVisitor/VegetarianVisitor = concrete visitors.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out visitor.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

IMPORTANT: Visitor is checked in the recap, but no dedicated implementation/example is available in the supplied PDFs. This is an illustrative extension of the menu example, not a claim that Visitor was taught using menus.
