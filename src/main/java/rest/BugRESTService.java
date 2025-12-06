package rest;

import model.Bug;
import jakarta.ws.rs.*;              // <-- au lieu de javax.ws.rs
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.ArrayList;

@Path("/bugs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BugRESTService {
    private static List<Bug> bugs = new ArrayList<>();

    @GET
    public List<Bug> getAllBugs() {
        return bugs;
    }

    @POST
    public void createBug(Bug bug) {
        bugs.add(bug);
    }

    @PUT
    @Path("/{id}")
    public void updateBug(@PathParam("id") int id, Bug bug) {
        bugs.removeIf(b -> b.getId() == id);
        bugs.add(bug);
    }

    @DELETE
    @Path("/{id}")
    public void deleteBug(@PathParam("id") int id) {
        bugs.removeIf(b -> b.getId() == id);
    }
}
