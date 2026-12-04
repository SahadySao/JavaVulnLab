package vulnlab.pathtraver.spring;

import java.io.File;
import java.nio.charset.StandardCharsets;
import org.springframework.util.Base64Utils;
import org.springframework.web.bind.annotation.*;

/** Cas SÛR : la clé est encodée en Base64 URL par Spring {@code Base64Utils} avant de servir de nom de
 *  fichier. La sortie Base64 ne contient ni point ni barre oblique significative : "../" est impossible.
 *  (Variante Spring de {@link PathSpringBase64Name}, qui utilise java.util.Base64.) */
@RestController
public class PathSpringBase64UtilsName {
    private static final String CACHE = "/var/app/cache";

    @GetMapping("/path/base64utils")
    public boolean handle(@RequestParam String key) {
        String name = Base64Utils.encodeToUrlSafeString(key.getBytes(StandardCharsets.UTF_8));
        return new File(CACHE, name).exists();
    }
}
