package vulnlab.xxe.spring;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import org.apache.commons.xml.secure.SecureDocumentBuilderFactory;
import org.xml.sax.InputSource;
import org.springframework.web.bind.annotation.*;

@RestController
public class XxeSpringSecureFactorySafe {

    @PostMapping("/xxe/xxespringsecurefactorysafe")
    public Object handle(@RequestBody String xml) throws Exception {
        DocumentBuilder db = SecureDocumentBuilderFactory.newInstance().newDocumentBuilder(); // fabrique durcie
        return db.parse(new InputSource(new StringReader(xml))).getDocumentElement().getNodeName();
    }
}
