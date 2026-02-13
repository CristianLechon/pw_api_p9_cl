package uce.edu.web.api.application.representation;

import java.time.LocalDateTime;

public class VehiculoRepresentation {

    private Integer id;
    private String marca;
    private String modelo;
    private String chasis;
    private LocalDateTime fechaFabricacion;
    private LocalDateTime fechaMAtricula;
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getChasis() {
        return chasis;
    }
    public void setChasis(String chasis) {
        this.chasis = chasis;
    }
    public LocalDateTime getFechaFabricacion() {
        return fechaFabricacion;
    }
    public void setFechaFabricacion(LocalDateTime fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }
    public LocalDateTime getFechaMAtricula() {
        return fechaMAtricula;
    }
    public void setFechaMAtricula(LocalDateTime fechaMAtricula) {
        this.fechaMAtricula = fechaMAtricula;
    }
}
