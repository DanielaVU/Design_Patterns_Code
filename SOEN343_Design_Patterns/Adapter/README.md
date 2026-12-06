# Adapter

**Lecture source:** After-midterm PDF pp. 45–51, 154–157

Stock data provider returns XML, but third-party analytics library expects JSON. Also includes the GooseAdapter from Duck Reunion.

## 1. What is it used for?

**Structural pattern.** Use it when an existing class is useful but its interface does not match what the client expects. A wrapper translates the request and delegates it.

**Exam clue:** Different interfaces, translation. The existing service does not need to change.

## 2. General anatomy

![General Adapter class diagram](diagrams/general.png)

[Open scalable SVG](diagrams/general.svg) · [Editable Graphviz source](diagrams/general.dot)

The general diagram is a teaching model of the pattern, not a claim that every implementation must contain every class or method.

## 3. Anatomy in the lecture example

### XML-to-JSON stock analytics

![XML-to-JSON stock analytics class diagram](diagrams/implementation.png)

[Open scalable SVG](diagrams/implementation.svg) · [Editable Graphviz source](diagrams/implementation.dot)

### Goose adapter

![Goose adapter class diagram](diagrams/goose.png)

[Open scalable SVG](diagrams/goose.svg) · [Editable Graphviz source](diagrams/goose.dot)

## 4. Match the roles

| General role | In this code |
|---|---|
| Target / ClientInterface | StockAnalytics / Quackable |
| Adapter | XmlToJsonAdapter / GooseAdapter |
| Service | AnalyticsLibrary / Goose |
| Client | CoreApplication / Main |

## 5. Who creates what, and who calls what?

Main gives CoreApplication an XmlToJsonAdapter. CoreApplication calls analyze(xml); the adapter converts the data and calls library.analyzeJson(json). In the duck example, quack() becomes goose.honk().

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
java -cp out adapter.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The XML/JSON schema and mock analytics service are illustrative: the lecture gives a diagram, not a real vendor API. The converter handles the example stock schema, not arbitrary XML.
