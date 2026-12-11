package org.apache.commons.xml.secure;

import javax.xml.parsers.DocumentBuilderFactory;

/** Bouchon d'Apache Commons XML Secure : la vraie classe renvoie une fabrique déjà durcie. */
public final class SecureDocumentBuilderFactory {
    private SecureDocumentBuilderFactory() {}

    public static DocumentBuilderFactory newInstance() {
        return DocumentBuilderFactory.newInstance();
    }
}
