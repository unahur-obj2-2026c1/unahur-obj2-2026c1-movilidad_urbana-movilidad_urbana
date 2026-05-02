package ar.edu.unahur.obj2.uml.alquileres;

import ar.edu.unahur.obj2.uml.usuarios.Usuario;
import ar.edu.unahur.obj2.uml.vehiculos.Vehiculo;

public class Alquiler {

    private String fechaInicio;
    private String fechaFin;
    private Usuario usuario;
    private Vehiculo tipoVehiculo;

    public Alquiler(String fechaInicio, String fechaFin, Usuario usuario, Vehiculo tipoVehiculo) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.usuario = usuario;
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Vehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }




}
