package ma.emsi.banque.web;

import ma.emsi.banque.entities.Compte;
import ma.emsi.banque.repositories.CompteRepository;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Path("/comptes")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class CompteRestJaxRSAPI {
    private final CompteRepository compteRepository;

    public CompteRestJaxRSAPI(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @GET
    public List<Compte> comptes() {
        return compteRepository.findAll();
    }

    @GET
    @Path("/{id}")
    public Response compte(@PathParam("id") Long id) {
        Optional<Compte> compte = compteRepository.findById(id);
        return compte.map(value -> Response.ok(value).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Compte save(Compte compte) {
        compte.setId(null);
        return compteRepository.save(compte);
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Compte compte) {
        if (!compteRepository.existsById(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        compte.setId(id);
        return Response.ok(compteRepository.save(compte)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (!compteRepository.existsById(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        compteRepository.deleteById(id);
        return Response.noContent().build();
    }
}
