package vulnlab.xss.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** SÛR (pour le XSS) : seule la LONGUEUR lue dépend de l'URL de la requête ; le contenu écrit est un tampon
  * fixe (java-sec-code SSRF.java : write(tampon, 0, longueur)). Le SSRF est un autre sujet. */
public class XssLongueurEcrite extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String adresse = request.getParameter("adresse");
        byte[] fixe = "image indisponible".getBytes();
        int longueur;
        try (InputStream in = new URL(adresse).openStream()) {
            longueur = Math.min(in.available(), fixe.length);
        }
        response.setContentType("text/html");
        response.getOutputStream().write(fixe, 0, longueur);
    }
}
