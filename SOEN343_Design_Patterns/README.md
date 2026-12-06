# SOEN 343 — Design pattern implementations

Independent Java study examples reconstructed from the two supplied lecture PDFs. Each folder has one public class/interface per source file, its own package, a `Main.java` client, and a README with the source PDF pages and participant mapping. Java 17+; no external dependencies. Open a folder and follow its README, or compile all folders from this root using `javac -d out */*.java` (Bash) and run e.g. `java -cp out iterator.Main`. In PowerShell: `javac -d out (Get-ChildItem -Recurse -Filter *.java).FullName`.

## UML study guide

**Open [START_HERE.html](START_HERE.html)** after extracting the ZIP to browse all patterns offline in a browser. Each folder also includes an expanded README and a matching `Study.html`. General anatomy and implementation diagrams are available as PNG previews, zoomable SVGs, and editable Graphviz DOT sources.

- 17 general anatomy diagrams and 23 example-specific diagrams (40 total).
- Every original source class is covered across the example diagrams, including nested classes. Selected dependencies are shown rather than every incidental Java dependency.
- All Java code and expected-output files are preserved unchanged.

## Index

- **Strategy** — Midterm PDF pp. 113–118 (iDuck). Duck simulator with independently interchangeable flying and quacking behaviors.
- **Singleton** — Midterm PDF pp. 139–141. All five initialization variants from the slides.
- **Bridge** — Midterm PDF pp. 142–145. Employee type and payment type are independent hierarchies; the shape/color example is also included.
- **Decorator** — After-midterm PDF pp. 3–25. Starbuzz Coffee: drinks decorated with milk, mocha, soy and whip.
- **State** — After-midterm PDF pp. 29–39. Mighty Gumball machine, including all four states and state transitions.
- **Adapter** — After-midterm PDF pp. 45–51, 154–157. Stock data provider returns XML, but third-party analytics library expects JSON. Also includes the GooseAdapter from Duck Reunion.
- **Facade** — After-midterm PDF pp. 53–59. Home theater: one watchMovie() call coordinates the popcorn popper, lights, screen, projector, amplifier and streaming player.
- **TemplateMethod** — After-midterm PDF pp. 63–73. Starbuzz coffee and tea recipes share a fixed sequence while subclasses implement the varying steps.
- **Builder** — After-midterm PDF pp. 76–87 (vacation planner, house, car/manual). Theme park vacation planning plus the car and manual example from the Director UML.
- **Command** — After-midterm PDF pp. 94–110. Remote control with interchangeable light and garage door commands, undo and history.
- **Iterator** — After-midterm PDF pp. 114–123. Pancake House (ArrayList) and Objectville Diner (fixed array) have a common traversal API. Includes the tree traversal example.
- **Composite** — After-midterm PDF pp. 125–138. Objectville menus now form a tree with a dessert submenu nested inside the diner menu.
- **AbstractFactory** — After-midterm PDF pp. 148–166 (Duck Reunion). DuckFactory and CountingDuckFactory create related families of plain or decorated quackables.
- **FactoryMethod** — After-midterm PDF pp. 141 and 163–165 (factory diagram and duck example). Single factory-method variant of the duck factory example: creator subclasses choose the quackable product.
- **Observer** — After-midterm PDF pp. 148–179, especially 172–178. Quackologist observes ducks; includes the combined Duck Reunion simulator with adapter, decorator, abstract factory, composite and iterator.
- **Memento** — Midterm PDF p. 111, slide 4 (editing Undo example). Text editor undo through snapshots of editor state.
- **Visitor** — After-midterm PDF p. 143 (recap only); pp. 130–137 (Composite example used as an illustrative domain). Visitor over the lecture menu tree to separate price and vegetarian-menu operations from the elements.

## Source boundaries

The primary scope is GoF-style object-oriented design patterns taught or explicitly identified in the supplied PDFs. Memento is an introductory mention; Factory Method is shown in the recap and factory diagram, while the concrete duck example is Abstract Factory; Visitor is checked in the recap but lacks a dedicated example. Those reconstructions are flagged in their folders. Prototype, Proxy and Chain of Responsibility are crossed out in the recap and are not implemented; other patterns without a source example are not invented. Strategy is included despite the inconsistent recap mark, because the midterm slides explicitly teach it. GRASP responsibility-assignment principles, architectural styles, general design principles and refactoring techniques are separate course topics, not included as GoF pattern implementations.

The code is original educational reconstruction, not a verbatim textbook or lecture code archive. Where slides give partial snippets, diagrams or examples only, runnable method bodies and sample data were supplied. The implementations focus on the main worked examples; incidental examples are not all independently implemented. Use for study, not as undisclosed assessed work.
