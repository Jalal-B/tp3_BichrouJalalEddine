package ma.emsi.bichroujalaleddine.tp3_bichroujalaleddine.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.bichroujalaleddine.tp3_bichroujalaleddine.llm.InfosTouristiques;
import ma.emsi.bichroujalaleddine.tp3_bichroujalaleddine.llm.LlmClientForGuideTouristique;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClientForGuideTouristique llmClient;

    @GET
    @Path("/lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response guideVilleOuPays(
            @PathParam("ville_ou_pays") String villeOuPays,
            @QueryParam("nb") @DefaultValue("2") int nb) {

        InfosTouristiques infos = llmClient.envoyer(villeOuPays, nb);

        return Response.ok(infos)
                .header("Access-Control-Allow-Origin", "*") // Pour tests bonus HTML local
                .header("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0")
                .header("Pragma", "no-cache")
                .header("Expires", "0")
                .build();
    }
}
