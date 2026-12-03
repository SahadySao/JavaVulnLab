package vulnlab.journal;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/** Sûr : getRequestURI(), getRequestURL() et getQueryString() ne sont pas décodés par le conteneur (spécification
  * Servlet) ; un retour à la ligne brut est interdit dans la ligne de requête : %0d%0a reste du texte. */
@RestController
public class JournalUriNonDecodee {
    private static final Logger log = LoggerFactory.getLogger(JournalUriNonDecodee.class);

    @GetMapping("/journal/introuvable/**")
    public String introuvable(HttpServletRequest request) {
        log.warn("Ressource introuvable : {}", request.getRequestURI());
        String adresse = request.getRequestURL().toString();
        log.warn("Adresse : " + adresse + "?" + request.getQueryString());
        return "introuvable";
    }
}
