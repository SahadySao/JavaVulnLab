package vulnlab.entete;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/** JAX-RS : nom de fichier de Content-Disposition recopié depuis un paramètre (concaténé dans la valeur). */
@Path("/entete/telechargement")
public class EnteteJaxrs {
    @GET
    public Response telecharger(@QueryParam("nom") String nom) {
        return Response.ok("ok").header("Content-Disposition", "attachment; filename=\"" + nom + "\"").build();
    }
}
