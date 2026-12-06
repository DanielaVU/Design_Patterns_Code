package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class Main {
    public static void main(String[] args) {
        StockAnalytics adapter = new XmlToJsonAdapter(new AnalyticsLibrary());
        new CoreApplication(adapter).run();
        Quackable goose = new GooseAdapter(new Goose());
        goose.quack();
    }
}
