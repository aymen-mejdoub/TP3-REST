package ressourceRest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import metier.Calculatrice;
import modele.Operation;

@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    private final Calculatrice calculatrice = new Calculatrice();

    @GET
    @Path("/add")
    public Operation add(@QueryParam("a") double a, @QueryParam("b") double b) {
        return new Operation("addition", a, b, calculatrice.addition(a, b));
    }

    @GET
    @Path("/sub")
    public Operation sub(@QueryParam("a") double a, @QueryParam("b") double b) {
        return new Operation("soustraction", a, b, calculatrice.subtraction(a, b));
    }

    @GET
    @Path("/mul")
    public Operation mul(@QueryParam("a") double a, @QueryParam("b") double b) {
        return new Operation("multiplication", a, b, calculatrice.multiplication(a, b));
    }

    @GET
    @Path("/div")
    public Operation div(@QueryParam("a") double a, @QueryParam("b") double b) {
        try {
            return new Operation("division", a, b, calculatrice.division(a, b));
        } catch (IllegalArgumentException ex) {
            throw new WebApplicationException(ex.getMessage(), Response.Status.BAD_REQUEST);
        }
    }
}