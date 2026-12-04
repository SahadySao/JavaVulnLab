package vulnlab.xxe.spring;

import java.io.StringReader;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;
import org.springframework.web.bind.annotation.*;

/**
 * Contre-exemple de XxeSpringPoiXmlHelper : MÊME forme (un XMLReader qui lit le corps de la requête),
 * mais le reader vient d'une fabrique SAX BRUTE (XMLReaderFactory.createXMLReader()), non durcie.
 * Doit rester signalé : la correction « fabrique durcie » ne doit pas écarter un reader quelconque.
 */
@RestController
public class XxeSpringPoiRawXmlReader {

    @PostMapping("/xxe/xxespringpoirawxmlreader")
    public Object handle(@RequestBody String xml) throws Exception {
        XMLReader reader = XMLReaderFactory.createXMLReader(); // SAX par défaut : vulnérable
        reader.setContentHandler(new DefaultHandler());
        reader.parse(new InputSource(new StringReader(xml)));
        return "ok";
    }
}
