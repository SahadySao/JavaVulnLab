package vulnlab.xxe.spring;

import java.io.StringReader;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.apache.poi.util.XMLHelper;
import org.springframework.web.bind.annotation.*;

/**
 * Sûr : le XMLReader est fourni par org.apache.poi.util.XMLHelper.newXMLReader(), une fabrique
 * DURCIE par Apache POI (DOCTYPE et entités externes désactivés en interne). Les protections ne sont
 * donc PAS écrites dans ce code — c'est le point : Tiresias doit reconnaître la fabrique durcie,
 * sinon il lève un faux positif (constaté sur datagear ExcelDataImportService.importXlsxSheet).
 */
@RestController
public class XxeSpringPoiXmlHelper {

    @PostMapping("/xxe/xxespringpoixmlhelper")
    public Object handle(@RequestBody String xml) throws Exception {
        XMLReader reader = XMLHelper.newXMLReader(); // fabrique durcie POI : entités externes désactivées
        reader.setContentHandler(new DefaultHandler());
        reader.parse(new InputSource(new StringReader(xml)));
        return "ok";
    }
}
