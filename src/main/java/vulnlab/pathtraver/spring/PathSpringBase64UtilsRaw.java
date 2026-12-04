package vulnlab.pathtraver.spring;

import java.io.File;
import org.springframework.util.Base64Utils;
import org.springframework.web.bind.annotation.*;

/** Cas VULNÉRABLE (témoin du précédent) : même import {@code Base64Utils}, mais la clé sert de nom de
 *  fichier SANS passer par l'encodage. "../../etc/passwd" remonte hors du cache. Prouve que l'encodage
 *  Base64 est bien ce qui neutralise {@link PathSpringBase64UtilsName}, et non la seule présence de l'import. */
@RestController
public class PathSpringBase64UtilsRaw {
    private static final String CACHE = "/var/app/cache";

    @GetMapping("/path/base64utils-raw")
    public boolean handle(@RequestParam String key) {
        // Base64Utils est importé mais appliqué à une AUTRE valeur : la clé n'est pas assainie.
        String unused = Base64Utils.encodeToUrlSafeString("audit".getBytes());
        return new File(CACHE, key).exists();
    }
}
