package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class XmlToJsonAdapter implements StockAnalytics {
    private final AnalyticsLibrary library;
    public XmlToJsonAdapter(AnalyticsLibrary library) { this.library = library; }
    public void analyze(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            Element stock = factory.newDocumentBuilder().parse(new InputSource(new StringReader(xml))).getDocumentElement();
            String symbol = stock.getElementsByTagName("symbol").item(0).getTextContent();
            if (!symbol.matches("[A-Z0-9.]+")) { throw new IllegalArgumentException("Invalid ticker"); }
            double price = Double.parseDouble(stock.getElementsByTagName("price").item(0).getTextContent());
            if (!Double.isFinite(price)) { throw new IllegalArgumentException("Invalid price"); }
            String json = "{\"symbol\":\"" + symbol + "\",\"price\":" + price + "}";
            library.analyzeJson(json);
        } catch (Exception exception) { throw new IllegalArgumentException("Invalid stock XML", exception); }
    }
}
