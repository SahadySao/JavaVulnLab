package vulnlab.pathtraver.spring;

import java.io.File;
import org.springframework.web.bind.annotation.*;

/** Contre-exemple de PathHutoolCheckSlip : MÊME forme, mais AUCUNE garde -> vulnérable. */
@RestController
public class PathHutoolNoGuard {
    private static final String DIR = "/var/app/reports";

    @GetMapping("/path/hutoolnoguard")
    public long handle(@RequestParam String name) throws Exception {
        File base = new File(DIR);
        File f = new File(base, name); // name = "../../etc/passwd" : aucune vérification
        return f.length();
    }
}
