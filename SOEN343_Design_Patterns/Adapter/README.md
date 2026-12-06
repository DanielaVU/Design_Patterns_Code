# Adapter

**Lecture source:** After-midterm PDF pp. 45–51, 154–157

Stock data provider returns XML, but third-party analytics library expects JSON. Also includes the GooseAdapter from Duck Reunion.

## Participants and reading order

StockAnalytics = target; XmlToJsonAdapter = adapter; AnalyticsLibrary = adaptee; CoreApplication = client.

## Run

From this folder (JDK 17+):

```sh
javac -d out *.java
java -cp out adapter.Main
```

Open `Main.java` to follow the client. The examples are reconstructed from the slides; missing method bodies, demo data and checks are supplied for a runnable study example.

The XML/JSON schema and mock analytics service are illustrative: the lecture gives a diagram, not a real vendor API. The converter handles the example stock schema, not arbitrary XML.
