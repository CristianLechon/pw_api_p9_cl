package uce.edu.web.api.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.application.representation.VehiculoRepresentation;
import uce.edu.web.api.domain.Vehiculo;
import uce.edu.web.api.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> listarTodos(){
        List<VehiculoRepresentation> list = new ArrayList<>();
        for (Vehiculo v : this.vehiculoRepository.listAll()) {
            list.add(this.mapperToVR(v));
        }
        return list;
    }

    @Transactional
    public void guardar( VehiculoRepresentation vr){
        this.vehiculoRepository.persist(this.mapperToV(vr));
    }

    private VehiculoRepresentation mapperToVR(Vehiculo vehiculo){
        VehiculoRepresentation vr = new VehiculoRepresentation();
        vr.setId(vehiculo.getId());
        vr.setMarca(vehiculo.getMarca());
        vr.setModelo(vehiculo.getModelo());
        vr.setChasis(vehiculo.getChasis());
        vr.setFechaFabricacion(vehiculo.getFechaFabricacion());
        vr.setFechaMAtricula(vehiculo.getFechaMAtricula());
        return vr;
    }

    private Vehiculo mapperToV(VehiculoRepresentation vr){
        Vehiculo v = new Vehiculo();
        v.setMarca(vr.getMarca());
        v.setModelo(vr.getModelo());
        v.setChasis(vr.getChasis());
        v.setFechaFabricacion(vr.getFechaFabricacion());
        v.setFechaMAtricula(vr.getFechaMAtricula());
        return v;
    }

}
