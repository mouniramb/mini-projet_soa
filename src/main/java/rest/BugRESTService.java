package rest;

import dao.BugDAO;
import model.Bug;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/bugs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BugRESTService {
    private final BugDAO bugDAO = new BugDAO();

    // Tous les bugs
    @GET
    public Response getAllBugs() {
        List<Bug> bugs = bugDAO.findAll();
        return Response.ok(bugs).build();
    }

    // Récupérer un bug par ID
    @GET
    @Path("/{id}")
    public Response getBug(@PathParam("id") int id) {
        Bug bug = bugDAO.findById(id);
        if (bug == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Bug avec l'ID " + id + " non trouvé").build();
        }
        return Response.ok(bug).build();
    }

    // Créer un bug
    @POST
    public Response createBug(Bug bug) {
        if (bug == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Bug non fourni").build();
        }
        Bug saved = bugDAO.save(bug);
        return Response.status(Response.Status.CREATED).entity(saved).build();
    }

    // Mettre à jour un bug
    @PUT
    @Path("/{id}")
    public Response updateBug(@PathParam("id") int id, Bug bug) {
        if (bug == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Bug non fourni").build();
        }
        bug.setId(id);
        Bug updated = bugDAO.update(bug);
        if (updated == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Bug avec l'ID " + id + " non trouvé").build();
        }
        return Response.ok(updated).build();
    }

    // Supprimer un bug
    @DELETE
    @Path("/{id}")
    public Response deleteBug(@PathParam("id") int id) {
        boolean deleted = bugDAO.delete(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Bug avec l'ID " + id + " non trouvé").build();
        }
        return Response.noContent().build(); // HTTP 204
    }
}

