package edu.upc.dsa.services;

import edu.upc.dsa.models.Badge;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import java.util.ArrayList;
import java.util.List;

@Api(value = "/user")
@Path("/user/{userId}/badges")
@Produces(MediaType.APPLICATION_JSON)
public class BadgeService {
    @GET
    @ApiOperation(value = "Insígnies del jugador", response = Badge.class, responseContainer = "List")
    public Response getBadges(@PathParam("userId") String userId, @Context UriInfo uri) {
        String assets = uri.getBaseUri().resolve("/assets/").toString();
        List<Badge> badges = new ArrayList<>();
        // Dades fictícies estables per a cada identificador, inclosos els UUID.
        if (Math.floorMod(userId.hashCode(), 2) == 0) {
            badges.add(new Badge("Mestre de les pistes", assets + "pista.png"));
            badges.add(new Badge("Explorador del campus", assets + "casc.png"));
        } else {
            badges.add(new Badge("Expert en cafè", assets + "cafe.png"));
            badges.add(new Badge("Caçador de fragments", assets + "fragment.png"));
        }
        return Response.ok(new GenericEntity<List<Badge>>(badges) {}).build();
    }
}
