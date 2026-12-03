package vulnlab.entete;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Sûr : en-tête maison sans effet connu (ni navigateur ni proxy ne l'interprètent), et les retours à la ligne
  * sont filtrés par le conteneur (Tomcat) : rien à injecter. Filtre EnteteSansEffet. */
@WebServlet("/entete/custom")
public class EnteteServletCustom extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String origin = request.getParameter("source");
        response.setHeader("X-Request-Source", origin);
        response.getWriter().write("ok");
    }
}
