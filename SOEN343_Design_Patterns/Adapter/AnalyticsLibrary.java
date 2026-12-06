package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class AnalyticsLibrary {
    public void analyzeJson(String json) { System.out.println("Analyzing JSON: " + json); }
}
