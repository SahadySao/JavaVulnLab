package vulnlab.zipslip;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/** Seul le dernier segment est gardé, puis validé par une regex qui exclut "..". */
public class ZipSlipFileNameRegexSafe {
    public void extract(InputStream archive, Path destDir) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(archive)) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                String name = Path.of(entry.getName()).getFileName().toString();
                if (!name.matches("[A-Za-z0-9_][A-Za-z0-9._-]*\\.jar")) {
                    throw new IOException("Nom de fichier invalide");
                }
                try (OutputStream os = Files.newOutputStream(destDir.resolve(name))) {
                    zis.transferTo(os);
                }
            }
        }
    }
}
