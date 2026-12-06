package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class CoreApplication {
    private final StockAnalytics analytics;
    public CoreApplication(StockAnalytics analytics) { this.analytics = analytics; }
    public void run() { analytics.analyze(new StockDataProvider().getStockData()); }
}
