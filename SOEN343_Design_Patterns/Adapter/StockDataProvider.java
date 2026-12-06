package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class StockDataProvider {
    public String getStockData() { return "<stock><symbol>ABC</symbol><price>123.45</price></stock>"; }
}
