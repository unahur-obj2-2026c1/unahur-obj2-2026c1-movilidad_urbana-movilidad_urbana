package ar.edu.unahur.obj2.uml;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.uml.sistemas.SistemaMovilidadUrbana;
import ar.edu.unahur.obj2.uml.usuarios.Usuario;
import ar.edu.unahur.obj2.uml.vehiculos.Bicicleta;
import ar.edu.unahur.obj2.uml.vehiculos.Monopatin;


public class SistemaTest {

    @Test
    public void
    dadoUnSistemaDeMovilidadUrbana_cuandoSumaUnaBicicletaNueva_entoncesElSistemaTieneUnaBicicletaDisponible() {
        SistemaMovilidadUrbana sistema = SistemaMovilidadUrbana.getInstancia();
        Bicicleta bicicleta = new Bicicleta("playera");
        sistema.agregarVehiculo(bicicleta);
        assert sistema.getVehiculosDisponibles().contains(bicicleta);
    }

    @Test
    public void
    dadoUnSistemaDeMovilidadUrbana_cuandoSumaUnMonopatinNuevo_entoncesElSistemaTieneUnMonopatinDisponible() {
        SistemaMovilidadUrbana sistema = SistemaMovilidadUrbana.getInstancia();
        Monopatin monopatin = new Monopatin("urbano");
        sistema.agregarVehiculo(monopatin);
        assert sistema.getVehiculosDisponibles().contains(monopatin);
    }

    @Test
    public void
    dadoUnUsuarioNachoYUnSistemaDeMovilidadUrbana_cuandoNachoAlquilaUnaBicicleta_entoncesElSistemaNoTieneLaBicicletaDisponible() {
        SistemaMovilidadUrbana sistema = SistemaMovilidadUrbana.getInstancia();
        Bicicleta bicicleta = new Bicicleta("playera");
        sistema.agregarVehiculo(bicicleta);
        Usuario nacho = new Usuario("Nacho");
        nacho.alquilarVehiculo(bicicleta, "2024-06-01", "2024-06-02");
        assert !sistema.getVehiculosDisponibles().contains(bicicleta);
    }

    @Test
    public void 
    DadaUnaBiciletaAlquiladaPorNacho_cuandoElSistemaConsultaLosVehiculosAlquiladosPorNacho_entoncesElSistemaDevuelveLaBicicleta() {
        SistemaMovilidadUrbana sistema = SistemaMovilidadUrbana.getInstancia();
        Bicicleta bicicleta = new Bicicleta("playera");
        sistema.agregarVehiculo(bicicleta);
        Usuario nacho = new Usuario("Nacho");
        nacho.alquilarVehiculo(bicicleta, "2024-06-01", "2024-06-02");
        assert sistema.getAlquileres().stream().anyMatch(alquiler -> alquiler.getTipoVehiculo().equals(bicicleta) && alquiler.getUsuario().equals(nacho));
    }
}
    }
