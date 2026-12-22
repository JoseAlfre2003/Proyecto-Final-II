package Jc;

import Jc.aplicacion.TransporteRepositorioFactory;
import Jc.aplicacion.TransporteSalidaFactory;
import Jc.dominio.*;
import Jc.presentacion.TransporteSalida;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion("config.json");
        TransporteRepositorioFactory repoFactory = new TransporteRepositorioFactory(config);

        List<Usuarios> usuarios = repoFactory.crearUsuarioRepositorio().getAll();
        List<Institucion> instituciones = repoFactory.crearInstitucionRepositorio().getAll();
        List<Ruta> rutas = repoFactory.crearRutaRepositorio().getAll();
        List<Asistencia> asistencias = repoFactory.crearAsistenciaRepositorio().getAll();
        List<Contrato_pago> contratos = repoFactory.crearContratoPagoRepositorio().getAll();

        TransporteSalidaFactory salidaFactory = new TransporteSalidaFactory(config);
        TransporteSalida salida = salidaFactory.crearSalida();
        salida.mostrar(usuarios, instituciones, rutas, asistencias, contratos);
    }
}
