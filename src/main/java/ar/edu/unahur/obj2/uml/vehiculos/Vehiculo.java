package ar.edu.unahur.obj2.uml.vehiculos;

public class Vehiculo {

    protected Boolean estaDisponible = true;

    public Vehiculo() {
    
    }

    public Boolean getEstaDisponible() {
        return estaDisponible;
    }

    protected void actualizarEstado(Boolean nuevoEstado) {
        this.estaDisponible = nuevoEstado;
    }

    public void cambiarEstado() {
        actualizarEstado(!this.estaDisponible);
    }
}
