package vulnlab.xss.servlet;

import java.io.IOException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** SÛR : encode() du projet remplace & < > " ' par leurs entités avant l'écriture (java-sec-code XSS.java). */
public class XssEncodeurMaison extends HttpServlet {

    private static String encode(String origine) {
        String s = origine.replace("&", "&amp;");
        s = s.replace("<", "&lt;");
        s = s.replace(">", "&gt;");
        s = s.replace("\"", "&quot;");
        s = s.replace("'", "&#x27;");
        return s;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nom = request.getParameter("nom");
        response.setContentType("text/html");
        response.getWriter().print("<p>Bonjour " + encode(nom) + "</p>");
    }
}
