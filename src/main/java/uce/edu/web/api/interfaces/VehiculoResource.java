package uce.edu.web.api.interfaces;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import uce.edu.web.api.application.VehiculoService;
import uce.edu.web.api.application.representation.VehiculoRepresentation;

@Path("/vehiculos")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public List<VehiculoRepresentation> listarTodos(){
        return this.vehiculoService.listarTodos();
    }

    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public void guardar(VehiculoRepresentation vr){
        this.vehiculoService.guardar(vr);
    }

}
