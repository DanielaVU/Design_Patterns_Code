package adapter;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

public class GooseAdapter implements Quackable {
    private final Goose goose;
    public GooseAdapter(Goose goose) { this.goose = goose; }
    public void quack() { goose.honk(); }
}
