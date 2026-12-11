package vulnlab.zipslip;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/** Garde canonique juste après new File(dir, nom), préfixe avec séparateur rangé dans une variable. */
public class ZipSlipCanonicalVariableSafe {
    public void extract(InputStream archive, File destDir) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(archive)) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File out = new File(destDir, entry.getName());
                String canonicalDir = destDir.getCanonicalPath() + File.separator;
                if (!out.getCanonicalPath().startsWith(canonicalDir)) {
                    throw new IOException("Entrée hors du dossier");
                }
                try (FileOutputStream fos = new FileOutputStream(out)) {
                    zis.transferTo(fos);
                }
            }
        }
    }
}
