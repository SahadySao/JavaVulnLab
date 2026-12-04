package vulnlab.pathtraver.spring;

import java.io.File;
import cn.hutool.core.io.FileUtil;
import org.springframework.web.bind.annotation.*;

/**
 * Sûr : Hutool FileUtil.checkSlip(parent, child) lève IllegalArgumentException si `child` sort de `parent`.
 * Garde de bibliothèque très répandue dans les projets Spring (constat réel : pig SysFileController
 * -> validateStoragePath -> FileUtil.checkSlip). Tiresias doit la reconnaître, sinon faux positif.
 */
@RestController
public class PathHutoolCheckSlip {
    private static final String DIR = "/var/app/reports";

    @GetMapping("/path/hutoolcheckslip")
    public long handle(@RequestParam String name) throws Exception {
        File base = new File(DIR);
        File f = new File(base, name);
        FileUtil.checkSlip(base, f); // lève si f n'est pas sous base
        return f.length();
    }
}
