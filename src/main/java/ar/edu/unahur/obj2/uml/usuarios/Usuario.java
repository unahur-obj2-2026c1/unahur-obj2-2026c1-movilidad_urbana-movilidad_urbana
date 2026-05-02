package ar.edu.unahur.obj2.uml.usuarios;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.uml.sistemas.SistemaMovilidadUrbana;
import ar.edu.unahur.obj2.uml.vehiculos.Vehiculo;

public class Usuario {

    private String nombre;
    private List<Vehiculo> vehiculosAlquilados;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.vehiculosAlquilados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void alquilarVehiculo(Vehiculo unVehiculo, String fechaInicio, String fechaFin) {
        SistemaMovilidadUrbana.getInstancia().alquilar(this, unVehiculo, fechaInicio, fechaFin);
        vehiculosAlquilados.add(unVehiculo);
    }

    public List<Vehiculo> getVehiculosAlquilados() {
        return vehiculosAlquilados;
    }

}
