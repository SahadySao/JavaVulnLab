package vulnlab.xss.servlet;

import java.io.IOException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** VULNÉRABLE : nettoyer() retire des espaces, elle n'échappe rien ("<" n'est pas remplacé par son entité). */
public class XssEncodeurMaisonPartiel extends HttpServlet {

    private static String nettoyer(String s) {
        return s.replace("  ", " ").trim();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nom = request.getParameter("nom");
        response.setContentType("text/html");
        response.getWriter().print("<p>Bonjour " + nettoyer(nom) + "</p>");
    }
}
