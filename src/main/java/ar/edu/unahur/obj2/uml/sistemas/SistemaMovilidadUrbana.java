package ar.edu.unahur.obj2.uml.sistemas;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.uml.alquileres.Alquiler;
import ar.edu.unahur.obj2.uml.usuarios.Usuario;
import ar.edu.unahur.obj2.uml.vehiculos.Vehiculo;

public class SistemaMovilidadUrbana {

    private static SistemaMovilidadUrbana instancia = new SistemaMovilidadUrbana();
    private List<Vehiculo> vehiculosDisponibles;
    private List<Alquiler> alquileres;

    private SistemaMovilidadUrbana() {
        this.vehiculosDisponibles = new ArrayList<>();
        this.alquileres = new ArrayList<>();
    }

    public static SistemaMovilidadUrbana getInstancia(){
        return instancia;
    }

    public void agregarVehiculo(Vehiculo unVehiculo) {
        vehiculosDisponibles.add(unVehiculo);
    }

    public List<Vehiculo> getVehiculosDisponibles() {
        return vehiculosDisponibles;
    }

    public void alquilar(Usuario unUsuario, Vehiculo unVehiculo, String fechaInicio, String fechaFin) {
        if (unVehiculo.getEstaDisponible()) {
            unVehiculo.cambiarEstado();
            this.vehiculosDisponibles.remove(unVehiculo);
            this.alquileres.add(new Alquiler(fechaInicio, fechaFin, unUsuario, unVehiculo));
        } else {
            throw new RuntimeException("El vehículo no está disponible para alquilar.");
        }
    }

    public List<Alquiler> getAlquileres() {
        return alquileres;
    }

    

}
