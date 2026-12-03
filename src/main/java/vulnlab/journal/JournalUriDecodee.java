package vulnlab.journal;

import jakarta.servlet.http.HttpServletRequest;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/** Vulnérable : l'URI est décodée avant le journal : /a%0d%0aFAUSSE-LIGNE écrit un vrai retour à la ligne. */
@RestController
public class JournalUriDecodee {
    private static final Logger log = LoggerFactory.getLogger(JournalUriDecodee.class);

    @GetMapping("/journal/decodee/**")
    public String decodee(HttpServletRequest request) {
        String chemin = URLDecoder.decode(request.getRequestURI(), StandardCharsets.UTF_8);
        log.warn("Ressource introuvable : {}", chemin);
        return "introuvable";
    }
}
